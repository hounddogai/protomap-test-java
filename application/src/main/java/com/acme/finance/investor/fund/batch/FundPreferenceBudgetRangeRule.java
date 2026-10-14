package com.acme.finance.investor.fund.batch;

import java.util.ArrayList;
import java.util.List;

public record FundPreferenceBudgetRangeRule(double min, double max) implements FundPreferenceRule {
    @Override
    public List<String> check(FundPreference item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
