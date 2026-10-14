package com.acme.finance.closeops.elimination.policy;

public record PercentEliminationPolicyAdjuster(double percent) implements EliminationPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(EliminationPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
