package com.acme.finance.credit.covenant.covenanttarget;

public record CapBatchedCovenantTargetAdjuster(double cap) implements BatchedCovenantTargetModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedCovenantTarget item, double value) {
        return Math.min(value, cap);
    }
}
