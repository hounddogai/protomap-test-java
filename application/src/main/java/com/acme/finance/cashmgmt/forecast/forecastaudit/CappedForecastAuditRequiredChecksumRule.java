package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.ArrayList;
import java.util.List;

public record CappedForecastAuditRequiredChecksumRule(String message) implements CappedForecastAuditRule {
    @Override
    public List<String> check(CappedForecastAudit item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
