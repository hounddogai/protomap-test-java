package com.acme.finance.taxops.nexus.ledger;

public record PercentSeasonalNexusSlotAdjuster(double percent) implements SeasonalNexusSlotAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalNexusSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
