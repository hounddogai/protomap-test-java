package com.acme.finance.investor.nav.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record FallbackNavRuleInterestRateRangeRule(double min, double max) implements FallbackNavRuleRule {
    @Override
    public List<String> check(FallbackNavRule item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
