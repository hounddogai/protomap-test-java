package com.acme.finance.credit.collateral.collateralbundle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedGlobalCollateralBundleAdjuster(
        Registry flags,
        String flag,
        double percent) implements GlobalCollateralBundleStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(GlobalCollateralBundle item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
