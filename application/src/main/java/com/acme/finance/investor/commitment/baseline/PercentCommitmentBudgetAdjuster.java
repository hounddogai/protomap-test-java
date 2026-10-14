package com.acme.finance.investor.commitment.baseline;

public record PercentCommitmentBudgetAdjuster(double percent) implements CommitmentBudgetModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CommitmentBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
