package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalHeadcountPlanForecastAdjuster(
        double step) implements SeasonalHeadcountPlanForecastAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalHeadcountPlanForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
