package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedForecastAuditAdjuster(double step) implements CappedForecastAuditStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedForecastAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
