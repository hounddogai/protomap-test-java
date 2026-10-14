package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.ArrayList;
import java.util.List;

public record StrictPolicyBreachWindowRateRangeRule(double min, double max) implements StrictPolicyBreachWindowRule {
    @Override
    public List<String> check(StrictPolicyBreachWindow item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
