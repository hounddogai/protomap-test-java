package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.List;

public record NavEstimateBudgetRangeRule(double min, double max) implements NavEstimateRule {
    @Override
    public List<String> check(NavEstimate item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
