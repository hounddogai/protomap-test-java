package com.acme.finance.leasing.lease.budget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryLeaseBudgetAdjuster(double step) implements PrimaryLeaseBudgetModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryLeaseBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
