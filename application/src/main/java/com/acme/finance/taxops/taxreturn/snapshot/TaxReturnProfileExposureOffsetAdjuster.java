package com.acme.finance.taxops.taxreturn.snapshot;

public record TaxReturnProfileExposureOffsetAdjuster(double weight) implements TaxReturnProfileAdjuster {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(TaxReturnProfile item, double value) {
        return value + item.getExposure() * weight;
    }
}
