package com.acme.finance.leasing.amortization.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAmortizationAllocationAdjuster(double step) implements AmortizationAllocationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AmortizationAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
