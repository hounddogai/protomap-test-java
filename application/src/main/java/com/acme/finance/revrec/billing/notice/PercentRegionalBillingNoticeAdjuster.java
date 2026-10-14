package com.acme.finance.revrec.billing.notice;

public record PercentRegionalBillingNoticeAdjuster(double percent) implements RegionalBillingNoticeModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalBillingNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
