package com.acme.finance.fpna.allocation.summary;

public record SeasonalAllocationPolicyDurationMinutesOffsetAdjuster(
        double weight) implements SeasonalAllocationPolicyFactor {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(SeasonalAllocationPolicy item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
