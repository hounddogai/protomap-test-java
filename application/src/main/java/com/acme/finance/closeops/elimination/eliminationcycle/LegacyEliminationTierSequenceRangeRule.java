package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.ArrayList;
import java.util.List;

public record LegacyEliminationTierSequenceRangeRule(int min, int max) implements LegacyEliminationTierRule {
    @Override
    public List<String> check(LegacyEliminationTier item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
