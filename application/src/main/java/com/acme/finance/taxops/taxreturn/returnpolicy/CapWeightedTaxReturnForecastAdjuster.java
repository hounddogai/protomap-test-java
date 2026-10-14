package com.acme.finance.taxops.taxreturn.returnpolicy;

public record CapWeightedTaxReturnForecastAdjuster(double cap) implements WeightedTaxReturnForecastStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedTaxReturnForecast item, double value) {
        return Math.min(value, cap);
    }
}
