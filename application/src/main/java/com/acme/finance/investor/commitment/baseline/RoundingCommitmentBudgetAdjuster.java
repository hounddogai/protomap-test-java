package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCommitmentBudgetAdjuster(double step) implements CommitmentBudgetModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CommitmentBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
