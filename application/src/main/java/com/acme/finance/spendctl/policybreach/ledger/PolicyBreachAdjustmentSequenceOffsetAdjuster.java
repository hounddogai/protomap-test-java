package com.acme.finance.spendctl.policybreach.ledger;

public record PolicyBreachAdjustmentSequenceOffsetAdjuster(double weight) implements PolicyBreachAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(PolicyBreachAdjustment item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
