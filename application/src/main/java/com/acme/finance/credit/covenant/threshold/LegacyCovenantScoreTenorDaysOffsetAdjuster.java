package com.acme.finance.credit.covenant.threshold;

public record LegacyCovenantScoreTenorDaysOffsetAdjuster(double weight) implements LegacyCovenantScoreAdjuster {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(LegacyCovenantScore item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
