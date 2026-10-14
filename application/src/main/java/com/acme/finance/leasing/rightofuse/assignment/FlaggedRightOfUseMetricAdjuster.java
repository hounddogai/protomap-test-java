package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRightOfUseMetricAdjuster(
        Registry flags,
        String flag,
        double percent) implements RightOfUseMetricAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RightOfUseMetric item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
