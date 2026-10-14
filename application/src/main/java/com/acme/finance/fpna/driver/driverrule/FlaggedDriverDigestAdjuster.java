package com.acme.finance.fpna.driver.driverrule;

import com.acme.finance.kit.flags.Registry;

public record FlaggedDriverDigestAdjuster(Registry flags, String flag, double percent) implements DriverDigestModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(DriverDigest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
