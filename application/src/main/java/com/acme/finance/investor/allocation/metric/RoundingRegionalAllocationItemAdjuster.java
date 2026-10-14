package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalAllocationItemAdjuster(double step) implements RegionalAllocationItemStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalAllocationItem item, double value) {
        return Numbers.roundTo(value, step);
    }
}
