package com.acme.finance.credit.collateral.target;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPrimaryCollateralTargetAdjuster(
        Registry flags,
        String flag,
        double percent) implements PrimaryCollateralTargetAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PrimaryCollateralTarget item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
