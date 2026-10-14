package com.acme.finance.taxops.taxlot.bundle;

public record CapTaxLotBundleAdjuster(double cap) implements TaxLotBundleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxLotBundle item, double value) {
        return Math.min(value, cap);
    }
}
