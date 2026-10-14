package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAmortizationBudgetAdjuster(
        Registry flags,
        String flag,
        double percent) implements AmortizationBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AmortizationBudget item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
