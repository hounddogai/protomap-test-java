package com.acme.finance.investor.allocation.metric;

public record CapFallbackAllocationDraftAdjuster(double cap) implements FallbackAllocationDraftStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackAllocationDraft item, double value) {
        return Math.min(value, cap);
    }
}
