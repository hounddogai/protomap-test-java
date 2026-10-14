package com.acme.finance.taxops.taxlot.cycle;

public record CapPendingTaxLotCycleAdjuster(double cap) implements PendingTaxLotCycleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingTaxLotCycle item, double value) {
        return Math.min(value, cap);
    }
}
