package com.acme.finance.closeops.elimination.window;

public record CapEliminationTargetAdjuster(double cap) implements EliminationTargetModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(EliminationTarget item, double value) {
        return Math.min(value, cap);
    }
}
