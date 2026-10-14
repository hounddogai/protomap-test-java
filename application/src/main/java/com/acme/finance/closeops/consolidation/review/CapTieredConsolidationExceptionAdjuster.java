package com.acme.finance.closeops.consolidation.review;

public record CapTieredConsolidationExceptionAdjuster(double cap) implements TieredConsolidationExceptionModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredConsolidationException item, double value) {
        return Math.min(value, cap);
    }
}
