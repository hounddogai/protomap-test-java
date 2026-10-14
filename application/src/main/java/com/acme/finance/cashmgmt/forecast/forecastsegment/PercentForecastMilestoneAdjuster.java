package com.acme.finance.cashmgmt.forecast.forecastsegment;

public record PercentForecastMilestoneAdjuster(double percent) implements ForecastMilestoneStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ForecastMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
