package com.acme.finance.closeops.consolidation.rule;

public record CapConsolidationScoreAdjuster(double cap) implements ConsolidationScoreModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ConsolidationScore item, double value) {
        return Math.min(value, cap);
    }
}
