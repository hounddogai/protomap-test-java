package com.acme.finance.closeops.journal.journalpolicy;

public record JournalManifestCapacityOffsetAdjuster(double weight) implements JournalManifestFactor {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(JournalManifest item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
