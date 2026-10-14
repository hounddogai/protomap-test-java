package com.acme.finance.taxops.taxlot.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxLotBudgetAdjuster(double step) implements TaxLotBudgetModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxLotBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
