package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAdaptiveRatingRuleAdjuster(
        Registry flags,
        String flag,
        double percent) implements AdaptiveRatingRuleFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AdaptiveRatingRule item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
