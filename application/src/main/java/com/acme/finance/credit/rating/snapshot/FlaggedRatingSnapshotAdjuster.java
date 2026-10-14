package com.acme.finance.credit.rating.snapshot;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRatingSnapshotAdjuster(Registry flags, String flag, double percent) implements RatingSnapshotStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RatingSnapshot item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
