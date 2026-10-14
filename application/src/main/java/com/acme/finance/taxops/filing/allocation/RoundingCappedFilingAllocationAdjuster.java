package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedFilingAllocationAdjuster(double step) implements CappedFilingAllocationModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedFilingAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
