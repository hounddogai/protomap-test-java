package com.acme.finance.leasing.amortization.template;

public record PercentAmortizationProfileAdjuster(double percent) implements AmortizationProfileAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AmortizationProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
