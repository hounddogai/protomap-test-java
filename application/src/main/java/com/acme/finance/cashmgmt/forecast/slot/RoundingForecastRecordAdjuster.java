package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingForecastRecordAdjuster(double step) implements ForecastRecordFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ForecastRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
