package com.acme.finance.fpna.planversion.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualPlanVersionForecastAdjuster(double step) implements ManualPlanVersionForecastFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualPlanVersionForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
