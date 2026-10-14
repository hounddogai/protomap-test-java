package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachTierNameLengthRule(int maxLength) implements LimitBreachTierRule {
    @Override
    public List<String> check(LimitBreachTier item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
