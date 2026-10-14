package com.acme.finance.closeops.elimination.segment;

public record EliminationTemplateBudgetOffsetAdjuster(double weight) implements EliminationTemplateFactor {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(EliminationTemplate item, double value) {
        return value + item.getBudget() * weight;
    }
}
