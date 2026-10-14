package com.acme.finance.credit.covenant.threshold;

import java.util.ArrayList;
import java.util.List;

public record StrictCovenantThresholdNameLengthRule(int maxLength) implements StrictCovenantThresholdRule {
    @Override
    public List<String> check(StrictCovenantThreshold item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
