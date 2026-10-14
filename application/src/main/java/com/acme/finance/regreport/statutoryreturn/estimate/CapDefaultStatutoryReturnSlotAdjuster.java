package com.acme.finance.regreport.statutoryreturn.estimate;

public record CapDefaultStatutoryReturnSlotAdjuster(double cap) implements DefaultStatutoryReturnSlotFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultStatutoryReturnSlot item, double value) {
        return Math.min(value, cap);
    }
}
