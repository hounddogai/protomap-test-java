package com.acme.finance.investor.commitment.baseline;

public record MinimumCommitmentBudgetAdjuster(double minimum) implements CommitmentBudgetModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CommitmentBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
