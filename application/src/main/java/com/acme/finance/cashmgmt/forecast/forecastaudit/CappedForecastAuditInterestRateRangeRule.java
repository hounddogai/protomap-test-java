package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.ArrayList;
import java.util.List;

public record CappedForecastAuditInterestRateRangeRule(double min, double max) implements CappedForecastAuditRule {
    @Override
    public List<String> check(CappedForecastAudit item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
