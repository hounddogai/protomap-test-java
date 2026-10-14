package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRightOfUseVarianceAdjuster(
        Registry flags,
        String flag,
        double percent) implements RightOfUseVarianceModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RightOfUseVariance item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
