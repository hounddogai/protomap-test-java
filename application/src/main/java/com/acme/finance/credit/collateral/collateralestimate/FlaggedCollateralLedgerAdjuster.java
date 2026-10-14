package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCollateralLedgerAdjuster(
        Registry flags,
        String flag,
        double percent) implements CollateralLedgerStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CollateralLedger item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
