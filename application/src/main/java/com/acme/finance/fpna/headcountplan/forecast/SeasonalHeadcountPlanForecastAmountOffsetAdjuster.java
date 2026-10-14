package com.acme.finance.fpna.headcountplan.forecast;

public record SeasonalHeadcountPlanForecastAmountOffsetAdjuster(
        double weight) implements SeasonalHeadcountPlanForecastAdjuster {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(SeasonalHeadcountPlanForecast item, double value) {
        return value + item.getAmount() * weight;
    }
}
