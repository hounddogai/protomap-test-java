package com.acme.finance.cashmgmt.pool.rule;

import java.util.ArrayList;
import java.util.List;

public record GlobalPoolTierLabelLengthRule(int maxLength) implements GlobalPoolTierRule {
    @Override
    public List<String> check(GlobalPoolTier item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
