package com.acme.finance.fpna.allocation.request;

public record PercentPendingAllocationProposalAdjuster(double percent) implements PendingAllocationProposalAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingAllocationProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
