package com.acme.finance.taxops.taxreturn.metric;

public record CapTaxReturnCycleAdjuster(double cap) implements TaxReturnCycleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxReturnCycle item, double value) {
        return Math.min(value, cap);
    }
}
