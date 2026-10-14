package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

public record CapLegacyStatutoryReturnSnapshotAdjuster(double cap) implements LegacyStatutoryReturnSnapshotFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyStatutoryReturnSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
