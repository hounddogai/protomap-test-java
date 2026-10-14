package com.acme.finance.investor.nav.proposal;

import java.util.List;

public record TieredLegacyNavProposalAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LegacyNavProposalModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LegacyNavProposal item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
