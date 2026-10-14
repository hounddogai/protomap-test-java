package com.acme.finance.investor.nav.rule;

import java.util.ArrayList;
import java.util.List;

public record NavTargetInterestRateRangeRule(double min, double max) implements NavTargetRule {
    @Override
    public List<String> check(NavTarget item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
