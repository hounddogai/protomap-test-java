package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.flags.Registry;

public record FlaggedGlobalDriverExceptionAdjuster(
        Registry flags,
        String flag,
        double percent) implements GlobalDriverExceptionModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(GlobalDriverException item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
