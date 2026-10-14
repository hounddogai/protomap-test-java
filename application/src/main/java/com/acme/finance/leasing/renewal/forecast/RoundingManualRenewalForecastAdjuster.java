package com.acme.finance.leasing.renewal.forecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualRenewalForecastAdjuster(double step) implements ManualRenewalForecastAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualRenewalForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
