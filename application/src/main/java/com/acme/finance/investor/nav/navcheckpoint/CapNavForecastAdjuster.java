package com.acme.finance.investor.nav.navcheckpoint;

public record CapNavForecastAdjuster(double cap) implements NavForecastStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NavForecast item, double value) {
        return Math.min(value, cap);
    }
}
