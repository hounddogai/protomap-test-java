package com.acme.finance.fpna.planversion.proposal;

import java.util.List;

public record TieredPlanVersionProposalAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PlanVersionProposalModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PlanVersionProposal item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
