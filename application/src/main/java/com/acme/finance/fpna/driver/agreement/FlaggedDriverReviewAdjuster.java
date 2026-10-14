package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.flags.Registry;

public record FlaggedDriverReviewAdjuster(Registry flags, String flag, double percent) implements DriverReviewModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(DriverReview item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
