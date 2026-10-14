package com.acme.finance.credit.creditline.assignment;

public record AdaptiveCreditLineManifestExpiresAtOffsetAdjuster(
        double weight) implements AdaptiveCreditLineManifestStep {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(AdaptiveCreditLineManifest item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
