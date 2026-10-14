package com.acme.finance.cashmgmt.forecast.forecastaudit;

public record CappedForecastAuditInterestRateOffsetAdjuster(double weight) implements CappedForecastAuditStep {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(CappedForecastAudit item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
