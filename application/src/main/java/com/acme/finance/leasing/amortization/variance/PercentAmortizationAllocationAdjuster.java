package com.acme.finance.leasing.amortization.variance;

public record PercentAmortizationAllocationAdjuster(double percent) implements AmortizationAllocationStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AmortizationAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
