package com.acme.finance.closeops.periodclose.budget;

public record MinimumPeriodCloseLedgerAdjuster(double minimum) implements PeriodCloseLedgerModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PeriodCloseLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
