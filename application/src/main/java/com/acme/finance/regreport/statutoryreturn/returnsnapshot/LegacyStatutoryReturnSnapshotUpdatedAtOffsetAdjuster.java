package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

public record LegacyStatutoryReturnSnapshotUpdatedAtOffsetAdjuster(
        double weight) implements LegacyStatutoryReturnSnapshotFactor {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(LegacyStatutoryReturnSnapshot item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
