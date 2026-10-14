package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.kit.flags.Registry;

public record FlaggedGlobalDriverRecordAdjuster(
        Registry flags,
        String flag,
        double percent) implements GlobalDriverRecordFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(GlobalDriverRecord item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
