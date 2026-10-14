package com.acme.finance.fpna.driver.window;

import com.acme.finance.kit.flags.Registry;

public record FlaggedDriverExceptionAdjuster(
        Registry flags,
        String flag,
        double percent) implements DriverExceptionModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(DriverException item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
