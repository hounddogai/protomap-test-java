package com.acme.finance.investor.allocation.metric;

public record FallbackAllocationDraftCeilingOffsetAdjuster(double weight) implements FallbackAllocationDraftStep {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(FallbackAllocationDraft item, double value) {
        return value + item.getCeiling() * weight;
    }
}
