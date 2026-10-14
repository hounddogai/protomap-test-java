package com.acme.finance.credit.creditline.proposal;

import java.util.List;

public record TieredRollingCreditLineProposalAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingCreditLineProposalFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingCreditLineProposal item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
