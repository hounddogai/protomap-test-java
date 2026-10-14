package com.acme.finance.leasing.lease.rollup;

import java.util.Map;

public record RegionPendingLeaseProposalAdjuster(Map<String, Double> factors) implements PendingLeaseProposalAdjuster {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(PendingLeaseProposal item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
