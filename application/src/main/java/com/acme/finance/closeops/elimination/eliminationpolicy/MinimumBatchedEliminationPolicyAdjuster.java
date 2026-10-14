package com.acme.finance.closeops.elimination.eliminationpolicy;

public record MinimumBatchedEliminationPolicyAdjuster(double minimum) implements BatchedEliminationPolicyModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedEliminationPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
