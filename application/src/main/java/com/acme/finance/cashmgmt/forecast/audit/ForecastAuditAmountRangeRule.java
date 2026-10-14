package com.acme.finance.cashmgmt.forecast.audit;

import java.util.ArrayList;
import java.util.List;

public record ForecastAuditAmountRangeRule(double min, double max) implements ForecastAuditRule {
    @Override
    public List<String> check(ForecastAudit item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
