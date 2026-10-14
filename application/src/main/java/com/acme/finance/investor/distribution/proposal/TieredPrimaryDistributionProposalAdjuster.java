package com.acme.finance.investor.distribution.proposal;

import java.util.List;

public record TieredPrimaryDistributionProposalAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryDistributionProposalModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryDistributionProposal item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
