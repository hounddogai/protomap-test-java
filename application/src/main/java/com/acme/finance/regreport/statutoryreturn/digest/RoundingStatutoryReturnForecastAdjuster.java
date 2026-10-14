package com.acme.finance.regreport.statutoryreturn.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStatutoryReturnForecastAdjuster(double step) implements StatutoryReturnForecastFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StatutoryReturnForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
