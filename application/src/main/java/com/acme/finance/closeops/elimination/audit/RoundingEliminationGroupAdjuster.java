package com.acme.finance.closeops.elimination.audit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingEliminationGroupAdjuster(double step) implements EliminationGroupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(EliminationGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
