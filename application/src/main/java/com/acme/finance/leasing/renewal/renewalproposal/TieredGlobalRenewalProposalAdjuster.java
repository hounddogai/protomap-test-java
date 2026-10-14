package com.acme.finance.leasing.renewal.renewalproposal;

import java.util.List;

public record TieredGlobalRenewalProposalAdjuster(
        List<Double> bounds,
        List<Double> rates) implements GlobalRenewalProposalAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(GlobalRenewalProposal item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
