package com.acme.finance.leasing.lease.notice;

import java.util.List;

public record TieredLeaseProposalAdjuster(List<Double> bounds, List<Double> rates) implements LeaseProposalModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LeaseProposal item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
