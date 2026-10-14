package com.acme.finance.taxops.nexus.ledger;

import java.util.Map;

public record NameSeasonalNexusSlotAdjuster(Map<String, Double> factors) implements SeasonalNexusSlotAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(SeasonalNexusSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
