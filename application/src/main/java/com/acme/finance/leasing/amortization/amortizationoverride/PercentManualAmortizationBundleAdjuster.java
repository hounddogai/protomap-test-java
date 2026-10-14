package com.acme.finance.leasing.amortization.amortizationoverride;

public record PercentManualAmortizationBundleAdjuster(double percent) implements ManualAmortizationBundleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualAmortizationBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
