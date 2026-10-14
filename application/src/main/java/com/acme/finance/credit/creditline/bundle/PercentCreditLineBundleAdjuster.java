package com.acme.finance.credit.creditline.bundle;

public record PercentCreditLineBundleAdjuster(double percent) implements CreditLineBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CreditLineBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
