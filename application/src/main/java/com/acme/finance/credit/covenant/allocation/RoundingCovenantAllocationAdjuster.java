package com.acme.finance.credit.covenant.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCovenantAllocationAdjuster(double step) implements CovenantAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CovenantAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
