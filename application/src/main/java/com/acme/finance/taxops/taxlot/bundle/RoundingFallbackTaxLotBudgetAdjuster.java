package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackTaxLotBudgetAdjuster(double step) implements FallbackTaxLotBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackTaxLotBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
