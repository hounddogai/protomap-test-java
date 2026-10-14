package com.acme.finance.credit.rating.threshold;

public record PercentRatingProposalAdjuster(double percent) implements RatingProposalAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RatingProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
