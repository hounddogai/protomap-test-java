package com.acme.finance.fpna.planversion.proposal;

public record MinimumManualPlanVersionForecastAdjuster(double minimum) implements ManualPlanVersionForecastFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualPlanVersionForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
