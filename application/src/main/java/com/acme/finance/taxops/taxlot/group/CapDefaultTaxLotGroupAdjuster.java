package com.acme.finance.taxops.taxlot.group;

public record CapDefaultTaxLotGroupAdjuster(double cap) implements DefaultTaxLotGroupAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultTaxLotGroup item, double value) {
        return Math.min(value, cap);
    }
}
