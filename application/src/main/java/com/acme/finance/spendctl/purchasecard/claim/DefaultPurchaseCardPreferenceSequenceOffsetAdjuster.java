package com.acme.finance.spendctl.purchasecard.claim;

public record DefaultPurchaseCardPreferenceSequenceOffsetAdjuster(
        double weight) implements DefaultPurchaseCardPreferenceFactor {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(DefaultPurchaseCardPreference item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
