package com.acme.finance.cashmgmt.pool.rule;

public record GlobalPoolTierDurationMinutesOffsetAdjuster(double weight) implements GlobalPoolTierModifier {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(GlobalPoolTier item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
