package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingExposureBudgetAdjuster(double step) implements ExposureBudgetModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ExposureBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
