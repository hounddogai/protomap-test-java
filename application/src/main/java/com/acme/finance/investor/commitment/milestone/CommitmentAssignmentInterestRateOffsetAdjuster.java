package com.acme.finance.investor.commitment.milestone;

public record CommitmentAssignmentInterestRateOffsetAdjuster(double weight) implements CommitmentAssignmentStep {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(CommitmentAssignment item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
