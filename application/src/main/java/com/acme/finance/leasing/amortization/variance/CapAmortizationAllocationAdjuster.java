package com.acme.finance.leasing.amortization.variance;

public record CapAmortizationAllocationAdjuster(double cap) implements AmortizationAllocationStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AmortizationAllocation item, double value) {
        return Math.min(value, cap);
    }
}
