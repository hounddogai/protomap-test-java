package com.acme.finance.investor.commitment.mapping;

public record PercentCommitmentQuotaAdjuster(double percent) implements CommitmentQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CommitmentQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
