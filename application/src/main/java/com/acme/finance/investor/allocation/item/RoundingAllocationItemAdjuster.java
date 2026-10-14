package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationItemAdjuster(double step) implements AllocationItemFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationItem item, double value) {
        return Numbers.roundTo(value, step);
    }
}
