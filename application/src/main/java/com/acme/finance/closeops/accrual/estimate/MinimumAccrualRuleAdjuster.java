package com.acme.finance.closeops.accrual.estimate;

public record MinimumAccrualRuleAdjuster(double minimum) implements AccrualRuleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AccrualRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
