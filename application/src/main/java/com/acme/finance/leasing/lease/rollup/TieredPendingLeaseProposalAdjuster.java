package com.acme.finance.leasing.lease.rollup;

import java.util.List;

public record TieredPendingLeaseProposalAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingLeaseProposalAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingLeaseProposal item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
