package com.acme.finance.leasing.amortization.group;

public record PercentAmortizationGroupAdjuster(double percent) implements AmortizationGroupStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AmortizationGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
