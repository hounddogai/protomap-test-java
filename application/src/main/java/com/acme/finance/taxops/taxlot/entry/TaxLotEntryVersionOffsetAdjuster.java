package com.acme.finance.taxops.taxlot.entry;

public record TaxLotEntryVersionOffsetAdjuster(double weight) implements TaxLotEntryAdjuster {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(TaxLotEntry item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
