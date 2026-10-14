package com.acme.finance.taxops.taxreturn.adjustment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRegionalTaxReturnAdjustmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements RegionalTaxReturnAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RegionalTaxReturnAdjustment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
