package com.acme.finance.regreport.statutoryreturn.returngroup;

public record CapTieredStatutoryReturnSnapshotAdjuster(double cap) implements TieredStatutoryReturnSnapshotStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredStatutoryReturnSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
