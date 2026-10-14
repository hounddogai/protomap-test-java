package com.acme.finance.taxops.nexus.recorditem;

import java.util.ArrayList;
import java.util.List;

public record NexusSlotUpdatedAtRangeRule(int min, int max) implements NexusSlotRule {
    @Override
    public List<String> check(NexusSlot item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
