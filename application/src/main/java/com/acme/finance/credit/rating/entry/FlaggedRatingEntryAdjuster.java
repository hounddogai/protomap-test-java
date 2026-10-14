package com.acme.finance.credit.rating.entry;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRatingEntryAdjuster(Registry flags, String flag, double percent) implements RatingEntryAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RatingEntry item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
