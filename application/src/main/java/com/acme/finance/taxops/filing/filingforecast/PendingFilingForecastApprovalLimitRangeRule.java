package com.acme.finance.taxops.filing.filingforecast;

import java.util.ArrayList;
import java.util.List;

public record PendingFilingForecastApprovalLimitRangeRule(double min, double max) implements PendingFilingForecastRule {
    @Override
    public List<String> check(PendingFilingForecast item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
