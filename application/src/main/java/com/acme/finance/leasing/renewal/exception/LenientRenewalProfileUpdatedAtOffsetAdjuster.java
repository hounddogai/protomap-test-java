package com.acme.finance.leasing.renewal.exception;

public record LenientRenewalProfileUpdatedAtOffsetAdjuster(double weight) implements LenientRenewalProfileAdjuster {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(LenientRenewalProfile item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
