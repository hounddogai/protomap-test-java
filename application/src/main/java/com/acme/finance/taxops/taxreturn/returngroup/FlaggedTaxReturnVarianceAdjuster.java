package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.flags.Registry;

public record FlaggedTaxReturnVarianceAdjuster(
        Registry flags,
        String flag,
        double percent) implements TaxReturnVarianceStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(TaxReturnVariance item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
