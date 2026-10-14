package com.acme.finance.fpna.planversion.proposal;

public record PlanVersionProposalFxRateOffsetAdjuster(double weight) implements PlanVersionProposalModifier {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(PlanVersionProposal item, double value) {
        return value + item.getFxRate() * weight;
    }
}
