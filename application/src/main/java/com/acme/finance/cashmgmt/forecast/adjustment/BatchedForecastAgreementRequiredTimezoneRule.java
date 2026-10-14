package com.acme.finance.cashmgmt.forecast.adjustment;

import java.util.ArrayList;
import java.util.List;

public record BatchedForecastAgreementRequiredTimezoneRule(String message) implements BatchedForecastAgreementRule {
    @Override
    public List<String> check(BatchedForecastAgreement item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
