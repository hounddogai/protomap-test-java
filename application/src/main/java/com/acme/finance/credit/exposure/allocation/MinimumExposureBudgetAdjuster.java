package com.acme.finance.credit.exposure.allocation;

public record MinimumExposureBudgetAdjuster(double minimum) implements ExposureBudgetModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ExposureBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
