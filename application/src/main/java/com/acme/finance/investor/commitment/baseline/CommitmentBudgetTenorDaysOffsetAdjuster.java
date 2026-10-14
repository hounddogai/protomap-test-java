package com.acme.finance.investor.commitment.baseline;

public record CommitmentBudgetTenorDaysOffsetAdjuster(double weight) implements CommitmentBudgetModifier {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(CommitmentBudget item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
