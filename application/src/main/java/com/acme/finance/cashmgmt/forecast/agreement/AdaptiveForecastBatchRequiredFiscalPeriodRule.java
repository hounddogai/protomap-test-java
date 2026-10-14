package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveForecastBatchRequiredFiscalPeriodRule(String message) implements AdaptiveForecastBatchRule {
    @Override
    public List<String> check(AdaptiveForecastBatch item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
