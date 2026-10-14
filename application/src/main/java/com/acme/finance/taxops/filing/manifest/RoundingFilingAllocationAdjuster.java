package com.acme.finance.taxops.filing.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingAllocationAdjuster(double step) implements FilingAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
