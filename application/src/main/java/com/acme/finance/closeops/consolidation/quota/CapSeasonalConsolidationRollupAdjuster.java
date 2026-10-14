package com.acme.finance.closeops.consolidation.quota;

public record CapSeasonalConsolidationRollupAdjuster(double cap) implements SeasonalConsolidationRollupFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalConsolidationRollup item, double value) {
        return Math.min(value, cap);
    }
}
