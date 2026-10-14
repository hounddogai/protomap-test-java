package com.acme.finance.fpna.planversion.proposal;

public record MinimumPlanVersionProposalAdjuster(double minimum) implements PlanVersionProposalModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PlanVersionProposal item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
