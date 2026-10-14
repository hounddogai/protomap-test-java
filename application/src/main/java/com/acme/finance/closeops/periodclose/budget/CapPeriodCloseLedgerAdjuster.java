package com.acme.finance.closeops.periodclose.budget;

public record CapPeriodCloseLedgerAdjuster(double cap) implements PeriodCloseLedgerModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PeriodCloseLedger item, double value) {
        return Math.min(value, cap);
    }
}
