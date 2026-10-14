package com.acme.finance.investor.fund.budget;

import java.util.ArrayList;
import java.util.List;

public record FundBudgetExposureRangeRule(double min, double max) implements FundBudgetRule {
    @Override
    public List<String> check(FundBudget item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
