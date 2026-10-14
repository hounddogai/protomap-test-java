package com.acme.finance.fpna.allocation.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationProposalAdjuster(double step) implements AllocationProposalModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
