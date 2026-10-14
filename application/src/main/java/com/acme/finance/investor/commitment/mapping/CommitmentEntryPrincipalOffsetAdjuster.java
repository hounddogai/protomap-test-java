package com.acme.finance.investor.commitment.mapping;

public record CommitmentEntryPrincipalOffsetAdjuster(double weight) implements CommitmentEntryStep {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(CommitmentEntry item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
