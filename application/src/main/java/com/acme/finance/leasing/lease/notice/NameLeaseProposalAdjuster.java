package com.acme.finance.leasing.lease.notice;

import java.util.Map;

public record NameLeaseProposalAdjuster(Map<String, Double> factors) implements LeaseProposalModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(LeaseProposal item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
