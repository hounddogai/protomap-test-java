package com.acme.finance.fpna.variance.variancebundle;

public record PendingVarianceCycleTaxRateOffsetAdjuster(double weight) implements PendingVarianceCycleStep {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(PendingVarianceCycle item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
