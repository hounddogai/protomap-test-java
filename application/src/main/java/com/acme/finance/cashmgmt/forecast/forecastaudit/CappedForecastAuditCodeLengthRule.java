package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.ArrayList;
import java.util.List;

public record CappedForecastAuditCodeLengthRule(int maxLength) implements CappedForecastAuditRule {
    @Override
    public List<String> check(CappedForecastAudit item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
