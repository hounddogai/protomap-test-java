package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.ArrayList;
import java.util.List;

public record PrimaryEliminationCycleLabelLengthRule(int maxLength) implements PrimaryEliminationCycleRule {
    @Override
    public List<String> check(PrimaryEliminationCycle item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
