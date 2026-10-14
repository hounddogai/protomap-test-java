package com.acme.finance.credit.exposure.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingExposureForecastAdjuster(double step) implements ExposureForecastFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ExposureForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
