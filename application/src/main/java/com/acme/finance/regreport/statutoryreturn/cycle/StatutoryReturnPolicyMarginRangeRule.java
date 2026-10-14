package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnPolicyMarginRangeRule(double min, double max) implements StatutoryReturnPolicyRule {
    @Override
    public List<String> check(StatutoryReturnPolicy item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
