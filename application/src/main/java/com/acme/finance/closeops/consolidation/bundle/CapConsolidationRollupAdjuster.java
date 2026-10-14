package com.acme.finance.closeops.consolidation.bundle;

public record CapConsolidationRollupAdjuster(double cap) implements ConsolidationRollupAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ConsolidationRollup item, double value) {
        return Math.min(value, cap);
    }
}
