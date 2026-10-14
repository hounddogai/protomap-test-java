package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.flags.Registry;

public record FlaggedTaxReturnBudgetAdjuster(
        Registry flags,
        String flag,
        double percent) implements TaxReturnBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(TaxReturnBudget item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
