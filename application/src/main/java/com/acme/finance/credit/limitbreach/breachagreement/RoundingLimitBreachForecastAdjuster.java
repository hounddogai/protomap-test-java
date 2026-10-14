package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLimitBreachForecastAdjuster(double step) implements LimitBreachForecastAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LimitBreachForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
