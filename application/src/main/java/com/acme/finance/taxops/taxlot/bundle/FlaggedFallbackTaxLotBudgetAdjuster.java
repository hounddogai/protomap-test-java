package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFallbackTaxLotBudgetAdjuster(
        Registry flags,
        String flag,
        double percent) implements FallbackTaxLotBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FallbackTaxLotBudget item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
