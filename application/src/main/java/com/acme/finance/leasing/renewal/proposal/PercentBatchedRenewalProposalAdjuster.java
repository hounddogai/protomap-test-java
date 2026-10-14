package com.acme.finance.leasing.renewal.proposal;

public record PercentBatchedRenewalProposalAdjuster(double percent) implements BatchedRenewalProposalAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedRenewalProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
