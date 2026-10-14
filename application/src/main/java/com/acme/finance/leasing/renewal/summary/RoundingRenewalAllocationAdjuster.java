package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRenewalAllocationAdjuster(double step) implements RenewalAllocationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RenewalAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
