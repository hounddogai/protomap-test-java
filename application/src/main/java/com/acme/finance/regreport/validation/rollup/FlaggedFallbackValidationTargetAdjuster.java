package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFallbackValidationTargetAdjuster(
        Registry flags,
        String flag,
        double percent) implements FallbackValidationTargetModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FallbackValidationTarget item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
