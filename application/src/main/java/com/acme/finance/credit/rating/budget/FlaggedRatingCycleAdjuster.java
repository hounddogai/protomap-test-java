package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRatingCycleAdjuster(Registry flags, String flag, double percent) implements RatingCycleFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RatingCycle item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
