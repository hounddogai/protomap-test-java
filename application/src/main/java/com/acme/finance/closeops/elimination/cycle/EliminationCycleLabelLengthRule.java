package com.acme.finance.closeops.elimination.cycle;

import java.util.ArrayList;
import java.util.List;

public record EliminationCycleLabelLengthRule(int maxLength) implements EliminationCycleRule {
    @Override
    public List<String> check(EliminationCycle item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
