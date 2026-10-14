package com.acme.finance.credit.covenant.tier;

import java.util.ArrayList;
import java.util.List;

public record RollingCovenantThresholdLabelLengthRule(int maxLength) implements RollingCovenantThresholdRule {
    @Override
    public List<String> check(RollingCovenantThreshold item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
