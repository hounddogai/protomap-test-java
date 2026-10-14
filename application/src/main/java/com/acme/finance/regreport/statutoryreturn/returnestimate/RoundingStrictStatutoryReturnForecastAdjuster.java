package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictStatutoryReturnForecastAdjuster(double step) implements StrictStatutoryReturnForecastStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictStatutoryReturnForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
