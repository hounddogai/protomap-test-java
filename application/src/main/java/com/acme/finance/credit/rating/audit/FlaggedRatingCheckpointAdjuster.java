package com.acme.finance.credit.rating.audit;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRatingCheckpointAdjuster(
        Registry flags,
        String flag,
        double percent) implements RatingCheckpointModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RatingCheckpoint item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
