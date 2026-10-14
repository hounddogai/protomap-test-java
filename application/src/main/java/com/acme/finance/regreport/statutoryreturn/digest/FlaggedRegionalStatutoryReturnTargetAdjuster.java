package com.acme.finance.regreport.statutoryreturn.digest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRegionalStatutoryReturnTargetAdjuster(
        Registry flags,
        String flag,
        double percent) implements RegionalStatutoryReturnTargetAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RegionalStatutoryReturnTarget item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
