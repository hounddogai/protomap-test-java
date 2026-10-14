package com.acme.finance.regreport.statutoryreturn.returngroup;

public record TieredStatutoryReturnSnapshotRevisionOffsetAdjuster(
        double weight) implements TieredStatutoryReturnSnapshotStep {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(TieredStatutoryReturnSnapshot item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
