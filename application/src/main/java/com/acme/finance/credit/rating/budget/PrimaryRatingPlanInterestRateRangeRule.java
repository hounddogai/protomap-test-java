package com.acme.finance.credit.rating.budget;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRatingPlanInterestRateRangeRule(double min, double max) implements PrimaryRatingPlanRule {
    @Override
    public List<String> check(PrimaryRatingPlan item) {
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
