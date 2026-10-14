package com.acme.finance.credit.rating.threshold;

import java.util.Map;

public record NameRatingProposalAdjuster(Map<String, Double> factors) implements RatingProposalAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(RatingProposal item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
