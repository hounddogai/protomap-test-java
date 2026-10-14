package com.acme.finance.credit.limitbreach.recorditem;

public record MinimumLimitBreachDraftAdjuster(double minimum) implements LimitBreachDraftFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LimitBreachDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
