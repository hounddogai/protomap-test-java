package com.acme.finance.investor.allocation.adjustment;

public record AllocationDigestGraceDaysOffsetAdjuster(double weight) implements AllocationDigestModifier {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(AllocationDigest item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
