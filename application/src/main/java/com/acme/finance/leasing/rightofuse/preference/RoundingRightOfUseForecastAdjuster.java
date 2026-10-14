package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRightOfUseForecastAdjuster(double step) implements RightOfUseForecastStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RightOfUseForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
