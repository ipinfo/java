package io.ipinfo.api.request;

import io.ipinfo.api.errors.ErrorResponseException;
import io.ipinfo.api.errors.RateLimitedException;
import io.ipinfo.api.model.IPResponseMax;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class IPRequestMax extends BaseRequest<IPResponseMax> {
    private final static String URL_FORMAT = "https://api.ipinfo.io/lookup/%s";
    private final String ip;

    public IPRequestMax(OkHttpClient client, String token, String ip) {
        super(client, token);
        this.ip = ip;
    }

    @Override
    public IPResponseMax handle() throws RateLimitedException {
        if (IPRequest.isBogon(ip)) {
            try {
                return new IPResponseMax(ip, true);
            } catch (Exception ex) {
                throw new ErrorResponseException(ex);
            }
        }

        String url = String.format(URL_FORMAT, ip);
        Request.Builder request = new Request.Builder().url(url).get();

        try (Response response = handleRequest(request)) {
            if (response == null || response.body() == null) {
                return null;
            }

            try {
                return gson.fromJson(response.body().string(), IPResponseMax.class);
            } catch (Exception ex) {
                throw new ErrorResponseException(ex);
            }
        }
    }
}
