package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRatingWindowAdjuster(Registry flags, String flag, double percent) implements RatingWindowModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RatingWindow item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
