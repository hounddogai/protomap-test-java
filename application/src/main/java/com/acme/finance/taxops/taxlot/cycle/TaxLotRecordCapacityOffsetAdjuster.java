package com.acme.finance.taxops.taxlot.cycle;

public record TaxLotRecordCapacityOffsetAdjuster(double weight) implements TaxLotRecordFactor {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(TaxLotRecord item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
