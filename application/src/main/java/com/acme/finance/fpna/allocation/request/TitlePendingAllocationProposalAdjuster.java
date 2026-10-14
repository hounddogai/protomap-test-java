package com.acme.finance.fpna.allocation.request;

import java.util.Map;

public record TitlePendingAllocationProposalAdjuster(
        Map<String, Double> factors) implements PendingAllocationProposalAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PendingAllocationProposal item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
