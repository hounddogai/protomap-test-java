package com.acme.finance.leasing.amortization.amortizationoverride;

public record ManualAmortizationBundleInterestRateOffsetAdjuster(
        double weight) implements ManualAmortizationBundleModifier {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(ManualAmortizationBundle item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
