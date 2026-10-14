package com.acme.finance.investor.commitment.forecast;

public record CommitmentSummaryMarginOffsetAdjuster(double weight) implements CommitmentSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(CommitmentSummary item, double value) {
        return value + item.getMargin() * weight;
    }
}
