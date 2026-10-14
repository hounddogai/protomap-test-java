package com.acme.finance.closeops.accrual.accrualassignment;

public record MinimumAccrualTemplateAdjuster(double minimum) implements AccrualTemplateModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AccrualTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
