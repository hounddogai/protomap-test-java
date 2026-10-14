package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.ArrayList;
import java.util.List;

public record PrimaryForecastAgreementRequiredTitleRule(String message) implements PrimaryForecastAgreementRule {
    @Override
    public List<String> check(PrimaryForecastAgreement item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
