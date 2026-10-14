package com.acme.finance.closeops.elimination.policy;

public record CapEliminationPolicyAdjuster(double cap) implements EliminationPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(EliminationPolicy item, double value) {
        return Math.min(value, cap);
    }
}
