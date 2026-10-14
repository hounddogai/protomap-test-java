package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRatingRollupAdjuster(Registry flags, String flag, double percent) implements RatingRollupModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RatingRollup item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
