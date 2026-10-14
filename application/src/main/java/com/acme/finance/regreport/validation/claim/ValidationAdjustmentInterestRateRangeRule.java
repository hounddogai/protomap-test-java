package com.acme.finance.regreport.validation.claim;

import java.util.ArrayList;
import java.util.List;

public record ValidationAdjustmentInterestRateRangeRule(double min, double max) implements ValidationAdjustmentRule {
    @Override
    public List<String> check(ValidationAdjustment item) {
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
