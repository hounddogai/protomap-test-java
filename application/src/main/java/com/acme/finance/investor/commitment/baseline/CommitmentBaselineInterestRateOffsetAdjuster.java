package com.acme.finance.investor.commitment.baseline;

public record CommitmentBaselineInterestRateOffsetAdjuster(double weight) implements CommitmentBaselineFactor {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(CommitmentBaseline item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
