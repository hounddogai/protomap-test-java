package com.acme.finance.taxops.nexus.ledger;

public record SeasonalNexusSlotMinimumOffsetAdjuster(double weight) implements SeasonalNexusSlotAdjuster {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(SeasonalNexusSlot item, double value) {
        return value + item.getMinimum() * weight;
    }
}
