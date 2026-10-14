package com.acme.finance.credit.limitbreach.breachbundle;

import java.util.ArrayList;
import java.util.List;

public record BatchedLimitBreachBundleUnitLengthRule(int maxLength) implements BatchedLimitBreachBundleRule {
    @Override
    public List<String> check(BatchedLimitBreachBundle item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
