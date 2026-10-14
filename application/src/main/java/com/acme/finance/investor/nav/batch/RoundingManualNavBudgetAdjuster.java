package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualNavBudgetAdjuster(double step) implements ManualNavBudgetFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualNavBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
