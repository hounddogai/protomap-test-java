package com.acme.finance.taxops.nexus.recorditem;

import java.util.ArrayList;
import java.util.List;

public record NexusSlotRateRangeRule(double min, double max) implements NexusSlotRule {
    @Override
    public List<String> check(NexusSlot item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
