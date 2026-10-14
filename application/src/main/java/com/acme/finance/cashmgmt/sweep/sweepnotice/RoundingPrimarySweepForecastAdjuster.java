package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimarySweepForecastAdjuster(double step) implements PrimarySweepForecastModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimarySweepForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
