package com.acme.finance.closeops.elimination.estimate;

public record EliminationScoreTaxRateOffsetAdjuster(double weight) implements EliminationScoreModifier {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(EliminationScore item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
