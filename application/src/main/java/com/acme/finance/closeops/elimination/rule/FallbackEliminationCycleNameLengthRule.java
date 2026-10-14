package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.List;

public record FallbackEliminationCycleNameLengthRule(int maxLength) implements FallbackEliminationCycleRule {
    @Override
    public List<String> check(FallbackEliminationCycle item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
