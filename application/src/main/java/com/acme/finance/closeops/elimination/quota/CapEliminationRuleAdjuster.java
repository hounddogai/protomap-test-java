package com.acme.finance.closeops.elimination.quota;

public record CapEliminationRuleAdjuster(double cap) implements EliminationRuleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(EliminationRule item, double value) {
        return Math.min(value, cap);
    }
}
