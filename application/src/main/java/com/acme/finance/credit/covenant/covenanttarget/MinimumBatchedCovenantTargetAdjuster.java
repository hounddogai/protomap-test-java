package com.acme.finance.credit.covenant.covenanttarget;

public record MinimumBatchedCovenantTargetAdjuster(double minimum) implements BatchedCovenantTargetModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedCovenantTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
