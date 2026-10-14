package com.acme.finance.fpna.scenario.draft;

public record WeightedScenarioCycleTenorDaysOffsetAdjuster(double weight) implements WeightedScenarioCycleFactor {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(WeightedScenarioCycle item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
