package com.acme.finance.taxops.taxlot.tier;

public record CapTaxLotGroupAdjuster(double cap) implements TaxLotGroupFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxLotGroup item, double value) {
        return Math.min(value, cap);
    }
}
