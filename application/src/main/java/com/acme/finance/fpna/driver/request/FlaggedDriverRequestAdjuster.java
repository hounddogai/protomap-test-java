package com.acme.finance.fpna.driver.request;

import com.acme.finance.kit.flags.Registry;

public record FlaggedDriverRequestAdjuster(
        Registry flags,
        String flag,
        double percent) implements DriverRequestAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(DriverRequest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
