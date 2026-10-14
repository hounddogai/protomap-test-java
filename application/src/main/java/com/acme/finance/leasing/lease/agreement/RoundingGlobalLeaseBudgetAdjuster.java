package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalLeaseBudgetAdjuster(double step) implements GlobalLeaseBudgetFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalLeaseBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
