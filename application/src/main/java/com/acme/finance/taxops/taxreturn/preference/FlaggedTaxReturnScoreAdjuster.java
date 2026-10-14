package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.flags.Registry;

public record FlaggedTaxReturnScoreAdjuster(Registry flags, String flag, double percent) implements TaxReturnScoreStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(TaxReturnScore item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
