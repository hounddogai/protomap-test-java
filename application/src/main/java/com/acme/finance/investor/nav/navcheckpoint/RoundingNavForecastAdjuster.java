package com.acme.finance.investor.nav.navcheckpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNavForecastAdjuster(double step) implements NavForecastStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NavForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
