package com.acme.finance.taxops.taxlot.checkpoint;

public record TaxLotCheckpointTaxRateOffsetAdjuster(double weight) implements TaxLotCheckpointStep {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(TaxLotCheckpoint item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
