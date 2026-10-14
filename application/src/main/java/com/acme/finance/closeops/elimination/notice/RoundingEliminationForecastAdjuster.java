package com.acme.finance.closeops.elimination.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingEliminationForecastAdjuster(double step) implements EliminationForecastFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(EliminationForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
