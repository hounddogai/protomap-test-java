package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxReturnBudgetAdjuster(double step) implements TaxReturnBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxReturnBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
