package com.acme.finance.fpna.planversion.proposal;

public record CapPlanVersionProposalAdjuster(double cap) implements PlanVersionProposalModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PlanVersionProposal item, double value) {
        return Math.min(value, cap);
    }
}
