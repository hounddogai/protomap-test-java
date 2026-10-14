package com.acme.finance.closeops.elimination.window;

import java.util.ArrayList;
import java.util.List;

public record EliminationSlotSequenceRangeRule(int min, int max) implements EliminationSlotRule {
    @Override
    public List<String> check(EliminationSlot item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
