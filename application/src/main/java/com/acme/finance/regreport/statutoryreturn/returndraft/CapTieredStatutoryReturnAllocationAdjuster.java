package com.acme.finance.regreport.statutoryreturn.returndraft;

public record CapTieredStatutoryReturnAllocationAdjuster(double cap) implements TieredStatutoryReturnAllocationStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredStatutoryReturnAllocation item, double value) {
        return Math.min(value, cap);
    }
}
