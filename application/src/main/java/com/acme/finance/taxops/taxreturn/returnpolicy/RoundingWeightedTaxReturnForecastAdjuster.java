package com.acme.finance.taxops.taxreturn.returnpolicy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedTaxReturnForecastAdjuster(double step) implements WeightedTaxReturnForecastStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedTaxReturnForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
