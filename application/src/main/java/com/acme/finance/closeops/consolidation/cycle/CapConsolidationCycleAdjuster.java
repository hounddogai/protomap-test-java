package com.acme.finance.closeops.consolidation.cycle;

public record CapConsolidationCycleAdjuster(double cap) implements ConsolidationCycleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ConsolidationCycle item, double value) {
        return Math.min(value, cap);
    }
}
