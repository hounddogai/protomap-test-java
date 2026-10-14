package com.acme.finance.taxops.withholding.review;

public record PercentWithholdingQuotaAdjuster(double percent) implements WithholdingQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WithholdingQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
