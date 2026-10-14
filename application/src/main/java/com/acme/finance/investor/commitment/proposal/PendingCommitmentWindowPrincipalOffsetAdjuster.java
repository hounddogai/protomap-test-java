package com.acme.finance.investor.commitment.proposal;

public record PendingCommitmentWindowPrincipalOffsetAdjuster(double weight) implements PendingCommitmentWindowStep {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(PendingCommitmentWindow item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
