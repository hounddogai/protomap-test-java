package com.acme.finance.investor.distribution.claim;

import java.util.Map;

public record UnitDistributionProposalAdjuster(Map<String, Double> factors) implements DistributionProposalModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(DistributionProposal item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
