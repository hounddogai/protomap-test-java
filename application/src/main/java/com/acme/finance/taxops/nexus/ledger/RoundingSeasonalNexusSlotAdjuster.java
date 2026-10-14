package com.acme.finance.taxops.nexus.ledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalNexusSlotAdjuster(double step) implements SeasonalNexusSlotAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalNexusSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
