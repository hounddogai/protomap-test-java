package com.acme.finance.fpna.driver.milestone;

public record PercentBatchedDriverProposalAdjuster(double percent) implements BatchedDriverProposalAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedDriverProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
