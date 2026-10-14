package com.acme.finance.investor.capitalcall.ledger;

public record LenientCapitalCallLedgerAmountOffsetAdjuster(double weight) implements LenientCapitalCallLedgerModifier {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(LenientCapitalCallLedger item, double value) {
        return value + item.getAmount() * weight;
    }
}
