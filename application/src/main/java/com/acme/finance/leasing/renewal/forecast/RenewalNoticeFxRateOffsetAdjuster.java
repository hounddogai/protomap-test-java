package com.acme.finance.leasing.renewal.forecast;

public record RenewalNoticeFxRateOffsetAdjuster(double weight) implements RenewalNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(RenewalNotice item, double value) {
        return value + item.getFxRate() * weight;
    }
}
