package com.acme.finance.investor.distribution.profile;

import java.util.Map;

public record CategoryCappedDistributionProposalAdjuster(
        Map<String, Double> factors) implements CappedDistributionProposalAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(CappedDistributionProposal item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
