package com.acme.finance.closeops.elimination.claim;

public record StrictEliminationExceptionAmountOffsetAdjuster(
        double weight) implements StrictEliminationExceptionModifier {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(StrictEliminationException item, double value) {
        return value + item.getAmount() * weight;
    }
}
