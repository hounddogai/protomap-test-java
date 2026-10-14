package com.acme.finance.credit.rating.threshold;

public record MinimumRatingProposalAdjuster(double minimum) implements RatingProposalAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RatingProposal item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
