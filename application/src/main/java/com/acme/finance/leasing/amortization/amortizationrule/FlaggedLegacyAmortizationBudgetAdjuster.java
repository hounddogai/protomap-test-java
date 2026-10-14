package com.acme.finance.leasing.amortization.amortizationrule;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLegacyAmortizationBudgetAdjuster(
        Registry flags,
        String flag,
        double percent) implements LegacyAmortizationBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LegacyAmortizationBudget item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
