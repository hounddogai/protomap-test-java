package com.acme.finance.credit.rating.threshold;

import java.util.List;

public record TieredRatingProposalAdjuster(List<Double> bounds, List<Double> rates) implements RatingProposalAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RatingProposal item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
