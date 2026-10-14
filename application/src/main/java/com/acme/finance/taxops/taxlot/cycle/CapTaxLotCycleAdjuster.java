package com.acme.finance.taxops.taxlot.cycle;

public record CapTaxLotCycleAdjuster(double cap) implements TaxLotCycleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxLotCycle item, double value) {
        return Math.min(value, cap);
    }
}
