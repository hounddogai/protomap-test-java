package com.acme.finance.fpna.planversion.proposal;

public record PercentPlanVersionProposalAdjuster(double percent) implements PlanVersionProposalModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PlanVersionProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
