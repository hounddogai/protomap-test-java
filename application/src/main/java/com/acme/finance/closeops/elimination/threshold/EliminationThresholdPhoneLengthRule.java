package com.acme.finance.closeops.elimination.threshold;

import java.util.ArrayList;
import java.util.List;

public record EliminationThresholdPhoneLengthRule(int maxLength) implements EliminationThresholdRule {
    @Override
    public List<String> check(EliminationThreshold item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
