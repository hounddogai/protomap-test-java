package com.acme.finance.investor.capitalcall.ledger;

public record MinimumLenientCapitalCallLedgerAdjuster(double minimum) implements LenientCapitalCallLedgerModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientCapitalCallLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
