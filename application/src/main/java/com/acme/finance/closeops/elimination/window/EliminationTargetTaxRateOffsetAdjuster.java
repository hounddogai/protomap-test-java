package com.acme.finance.closeops.elimination.window;

public record EliminationTargetTaxRateOffsetAdjuster(double weight) implements EliminationTargetModifier {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(EliminationTarget item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
