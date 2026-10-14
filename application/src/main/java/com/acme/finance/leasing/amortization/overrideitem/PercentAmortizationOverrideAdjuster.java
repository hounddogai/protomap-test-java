package com.acme.finance.leasing.amortization.overrideitem;

public record PercentAmortizationOverrideAdjuster(double percent) implements AmortizationOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AmortizationOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
