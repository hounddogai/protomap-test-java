package com.acme.finance.taxops.nexus.ledger;

import java.util.ArrayList;
import java.util.List;

public record SeasonalNexusSlotThresholdRangeRule(double min, double max) implements SeasonalNexusSlotRule {
    @Override
    public List<String> check(SeasonalNexusSlot item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
