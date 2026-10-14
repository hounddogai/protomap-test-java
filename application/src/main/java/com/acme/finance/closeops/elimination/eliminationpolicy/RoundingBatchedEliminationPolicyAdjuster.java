package com.acme.finance.closeops.elimination.eliminationpolicy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedEliminationPolicyAdjuster(double step) implements BatchedEliminationPolicyModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedEliminationPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
