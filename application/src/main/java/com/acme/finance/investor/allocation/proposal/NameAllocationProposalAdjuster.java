package com.acme.finance.investor.allocation.proposal;

import java.util.Map;

public record NameAllocationProposalAdjuster(Map<String, Double> factors) implements AllocationProposalAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(AllocationProposal item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
