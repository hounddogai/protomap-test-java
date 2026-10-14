package com.acme.finance.fpna.planversion.proposal;

import java.util.Map;

public record NamePlanVersionProposalAdjuster(Map<String, Double> factors) implements PlanVersionProposalModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PlanVersionProposal item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
