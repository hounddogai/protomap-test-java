package com.acme.finance.closeops.consolidation.consolidationrule;

public record CapConsolidationRecordAdjuster(double cap) implements ConsolidationRecordModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ConsolidationRecord item, double value) {
        return Math.min(value, cap);
    }
}
