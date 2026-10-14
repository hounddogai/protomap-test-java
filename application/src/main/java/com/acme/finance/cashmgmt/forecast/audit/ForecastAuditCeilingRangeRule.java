package com.acme.finance.cashmgmt.forecast.audit;

import java.util.ArrayList;
import java.util.List;

public record ForecastAuditCeilingRangeRule(double min, double max) implements ForecastAuditRule {
    @Override
    public List<String> check(ForecastAudit item) {
        double value = item.getCeiling();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ceiling %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ceiling %s is above %s", value, max));
        }
        return problems;
    }
}
