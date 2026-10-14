package com.acme.finance.cashmgmt.forecast.adjustment;

import java.util.ArrayList;
import java.util.List;

public record ForecastAgreementMinimumRangeRule(double min, double max) implements ForecastAgreementRule {
    @Override
    public List<String> check(ForecastAgreement item) {
        double value = item.getMinimum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("minimum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("minimum %s is above %s", value, max));
        }
        return problems;
    }
}
