package com.acme.finance.closeops.periodclose.budget;

public record PercentPeriodCloseLedgerAdjuster(double percent) implements PeriodCloseLedgerModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PeriodCloseLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
