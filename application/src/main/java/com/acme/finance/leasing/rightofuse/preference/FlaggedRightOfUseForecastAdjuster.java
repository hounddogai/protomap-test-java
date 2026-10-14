package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRightOfUseForecastAdjuster(
        Registry flags,
        String flag,
        double percent) implements RightOfUseForecastStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RightOfUseForecast item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
