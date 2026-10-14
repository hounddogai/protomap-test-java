package com.acme.finance.investor.commitment.mapping;

public record CapCommitmentQuotaAdjuster(double cap) implements CommitmentQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CommitmentQuota item, double value) {
        return Math.min(value, cap);
    }
}
