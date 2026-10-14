package com.acme.finance.closeops.consolidation.consolidationtarget;

public record CapStrictConsolidationTargetAdjuster(double cap) implements StrictConsolidationTargetAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictConsolidationTarget item, double value) {
        return Math.min(value, cap);
    }
}
