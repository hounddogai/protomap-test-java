package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.flags.Registry;

public record FlaggedTaxReturnCycleAdjuster(Registry flags, String flag, double percent) implements TaxReturnCycleStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(TaxReturnCycle item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
