package com.acme.finance.credit.rating.threshold;

public record CapRatingProposalAdjuster(double cap) implements RatingProposalAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RatingProposal item, double value) {
        return Math.min(value, cap);
    }
}
