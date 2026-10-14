package com.acme.finance.fpna.headcountplan.forecast;

public record PercentSeasonalHeadcountPlanForecastAdjuster(
        double percent) implements SeasonalHeadcountPlanForecastAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalHeadcountPlanForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
