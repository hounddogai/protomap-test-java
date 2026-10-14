package com.acme.finance.credit.creditline.audit;

public record MinimumPendingCreditLineWindowAdjuster(double minimum) implements PendingCreditLineWindowModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingCreditLineWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
