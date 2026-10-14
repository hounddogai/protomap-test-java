package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.flags.Registry;

public record FlaggedConsolidationReviewAdjuster(
        Registry flags,
        String flag,
        double percent) implements ConsolidationReviewFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ConsolidationReview item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
