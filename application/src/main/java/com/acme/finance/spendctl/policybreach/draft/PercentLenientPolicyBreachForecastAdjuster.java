package com.acme.finance.spendctl.policybreach.draft;

public record PercentLenientPolicyBreachForecastAdjuster(double percent) implements LenientPolicyBreachForecastStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientPolicyBreachForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
