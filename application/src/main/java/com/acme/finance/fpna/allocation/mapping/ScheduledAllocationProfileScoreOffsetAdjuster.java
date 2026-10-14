package com.acme.finance.fpna.allocation.mapping;

public record ScheduledAllocationProfileScoreOffsetAdjuster(
        double weight) implements ScheduledAllocationProfileAdjuster {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(ScheduledAllocationProfile item, double value) {
        return value + item.getScore() * weight;
    }
}
