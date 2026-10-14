package com.acme.finance.regreport.validation.digest;

import java.util.ArrayList;
import java.util.List;

public record ValidationPreferenceInterestRateRangeRule(double min, double max) implements ValidationPreferenceRule {
    @Override
    public List<String> check(ValidationPreference item) {
        double value = item.getInterestRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("interest rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("interest rate %s is above %s", value, max));
        }
        return problems;
    }
}
