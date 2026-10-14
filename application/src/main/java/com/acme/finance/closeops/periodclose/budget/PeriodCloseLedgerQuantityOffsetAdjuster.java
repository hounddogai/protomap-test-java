package com.acme.finance.closeops.periodclose.budget;

public record PeriodCloseLedgerQuantityOffsetAdjuster(double weight) implements PeriodCloseLedgerModifier {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(PeriodCloseLedger item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
