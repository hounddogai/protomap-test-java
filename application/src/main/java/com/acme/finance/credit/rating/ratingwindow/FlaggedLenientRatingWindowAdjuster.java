package com.acme.finance.credit.rating.ratingwindow;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLenientRatingWindowAdjuster(
        Registry flags,
        String flag,
        double percent) implements LenientRatingWindowFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LenientRatingWindow item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
