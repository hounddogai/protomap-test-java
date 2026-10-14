package com.acme.finance.fpna.allocation.window;

public record CappedAllocationDraftInterestRateOffsetAdjuster(double weight) implements CappedAllocationDraftModifier {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(CappedAllocationDraft item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
