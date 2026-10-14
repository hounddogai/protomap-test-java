package com.acme.finance.regreport.validation.budget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictValidationBudgetAdjuster(double step) implements StrictValidationBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictValidationBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
