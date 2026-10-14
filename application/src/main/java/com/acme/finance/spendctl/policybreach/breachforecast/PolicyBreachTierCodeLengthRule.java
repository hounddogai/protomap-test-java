package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachTierCodeLengthRule(int maxLength) implements PolicyBreachTierRule {
    @Override
    public List<String> check(PolicyBreachTier item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
