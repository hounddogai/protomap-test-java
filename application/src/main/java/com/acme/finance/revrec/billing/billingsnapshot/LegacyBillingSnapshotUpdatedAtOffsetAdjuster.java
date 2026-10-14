package com.acme.finance.revrec.billing.billingsnapshot;

public record LegacyBillingSnapshotUpdatedAtOffsetAdjuster(double weight) implements LegacyBillingSnapshotFactor {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(LegacyBillingSnapshot item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
