package com.acme.finance.leasing.renewal.forecast;

public record CapRenewalNoticeAdjuster(double cap) implements RenewalNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RenewalNotice item, double value) {
        return Math.min(value, cap);
    }
}
