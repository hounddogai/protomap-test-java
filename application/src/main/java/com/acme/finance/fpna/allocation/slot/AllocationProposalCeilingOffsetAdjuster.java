package com.acme.finance.fpna.allocation.slot;

public record AllocationProposalCeilingOffsetAdjuster(double weight) implements AllocationProposalModifier {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(AllocationProposal item, double value) {
        return value + item.getCeiling() * weight;
    }
}
