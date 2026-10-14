package com.acme.finance.investor.nav.navcheckpoint;

public record PercentNavForecastAdjuster(double percent) implements NavForecastStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NavForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
