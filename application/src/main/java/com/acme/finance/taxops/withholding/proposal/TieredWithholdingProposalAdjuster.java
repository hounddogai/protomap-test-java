package com.acme.finance.taxops.withholding.proposal;

import java.util.List;

public record TieredWithholdingProposalAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WithholdingProposalFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WithholdingProposal item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
