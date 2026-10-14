package com.acme.finance.investor.commitment.mapping;

public record MinimumCommitmentQuotaAdjuster(double minimum) implements CommitmentQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CommitmentQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
