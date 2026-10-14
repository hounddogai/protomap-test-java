package com.acme.finance.credit.covenant.tier;

import java.util.ArrayList;
import java.util.List;

public record WeightedCovenantTierLabelLengthRule(int maxLength) implements WeightedCovenantTierRule {
    @Override
    public List<String> check(WeightedCovenantTier item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
