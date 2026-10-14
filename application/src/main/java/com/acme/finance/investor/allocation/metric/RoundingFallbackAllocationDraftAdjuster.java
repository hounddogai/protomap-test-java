package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackAllocationDraftAdjuster(double step) implements FallbackAllocationDraftStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackAllocationDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
