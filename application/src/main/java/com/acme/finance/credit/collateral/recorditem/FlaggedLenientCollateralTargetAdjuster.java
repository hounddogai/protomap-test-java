package com.acme.finance.credit.collateral.recorditem;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLenientCollateralTargetAdjuster(
        Registry flags,
        String flag,
        double percent) implements LenientCollateralTargetStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LenientCollateralTarget item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
