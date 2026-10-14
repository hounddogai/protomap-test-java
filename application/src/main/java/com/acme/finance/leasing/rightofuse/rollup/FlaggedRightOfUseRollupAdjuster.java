package com.acme.finance.leasing.rightofuse.rollup;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRightOfUseRollupAdjuster(
        Registry flags,
        String flag,
        double percent) implements RightOfUseRollupAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RightOfUseRollup item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
