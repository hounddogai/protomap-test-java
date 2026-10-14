package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

public record CapLenientConsolidationRuleAdjuster(double cap) implements LenientConsolidationRuleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientConsolidationRule item, double value) {
        return Math.min(value, cap);
    }
}
