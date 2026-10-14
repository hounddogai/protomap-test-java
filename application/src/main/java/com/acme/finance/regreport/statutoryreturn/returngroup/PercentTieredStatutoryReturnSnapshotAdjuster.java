package com.acme.finance.regreport.statutoryreturn.returngroup;

public record PercentTieredStatutoryReturnSnapshotAdjuster(
        double percent) implements TieredStatutoryReturnSnapshotStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredStatutoryReturnSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
