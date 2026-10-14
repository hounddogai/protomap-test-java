package com.acme.finance.investor.allocation.metric;

public record MinimumFallbackAllocationDraftAdjuster(double minimum) implements FallbackAllocationDraftStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackAllocationDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
