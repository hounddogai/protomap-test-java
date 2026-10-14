package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.ArrayList;
import java.util.List;

public record PrimaryForecastAgreementSummaryLengthRule(int maxLength) implements PrimaryForecastAgreementRule {
    @Override
    public List<String> check(PrimaryForecastAgreement item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
