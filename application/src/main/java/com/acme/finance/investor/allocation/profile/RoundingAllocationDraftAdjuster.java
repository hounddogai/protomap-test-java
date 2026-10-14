package com.acme.finance.investor.allocation.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationDraftAdjuster(double step) implements AllocationDraftFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
