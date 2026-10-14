package com.acme.finance.taxops.withholding.withholdingreview;

public record WithholdingCycleQuantityOffsetAdjuster(double weight) implements WithholdingCycleStep {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(WithholdingCycle item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
