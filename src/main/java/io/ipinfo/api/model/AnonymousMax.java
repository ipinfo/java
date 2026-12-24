package io.ipinfo.api.model;

public class AnonymousMax {
    private final String name;
    private final Boolean is_proxy;
    private final Boolean is_relay;
    private final Boolean is_tor;
    private final Boolean is_vpn;
    private final Boolean is_res_proxy;
    private final String last_seen;
    private final Integer percent_days_seen;

    public AnonymousMax(
            String name,
            Boolean is_proxy,
            Boolean is_relay,
            Boolean is_tor,
            Boolean is_vpn,
            Boolean is_res_proxy,
            String last_seen,
            Integer percent_days_seen
    ) {
        this.name = name;
        this.is_proxy = is_proxy;
        this.is_relay = is_relay;
        this.is_tor = is_tor;
        this.is_vpn = is_vpn;
        this.is_res_proxy = is_res_proxy;
        this.last_seen = last_seen;
        this.percent_days_seen = percent_days_seen;
    }

    public String getName() {
        return name;
    }

    public Boolean getIsProxy() {
        return is_proxy;
    }

    public Boolean getIsRelay() {
        return is_relay;
    }

    public Boolean getIsTor() {
        return is_tor;
    }

    public Boolean getIsVpn() {
        return is_vpn;
    }

    public Boolean getIsResProxy() {
        return is_res_proxy;
    }

    public String getLastSeen() {
        return last_seen;
    }

    public Integer getPercentDaysSeen() {
        return percent_days_seen;
    }

    @Override
    public String toString() {
        return "AnonymousMax{" +
                "name='" + name + '\'' +
                ", is_proxy=" + is_proxy +
                ", is_relay=" + is_relay +
                ", is_tor=" + is_tor +
                ", is_vpn=" + is_vpn +
                ", is_res_proxy=" + is_res_proxy +
                ", last_seen='" + last_seen + '\'' +
                ", percent_days_seen=" + percent_days_seen +
                '}';
    }
}
