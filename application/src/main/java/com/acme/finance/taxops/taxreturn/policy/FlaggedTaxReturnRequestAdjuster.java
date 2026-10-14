package com.acme.finance.taxops.taxreturn.policy;

import com.acme.finance.kit.flags.Registry;

public record FlaggedTaxReturnRequestAdjuster(
        Registry flags,
        String flag,
        double percent) implements TaxReturnRequestAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(TaxReturnRequest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
