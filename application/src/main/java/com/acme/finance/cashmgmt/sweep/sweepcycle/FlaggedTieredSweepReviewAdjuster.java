package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedTieredSweepReviewAdjuster(
        Registry flags,
        String flag,
        double percent) implements TieredSweepReviewModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(TieredSweepReview item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
