package com.acme.finance.credit.creditline.segment;

public record ScheduledCreditLineManifestThresholdOffsetAdjuster(
        double weight) implements ScheduledCreditLineManifestFactor {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(ScheduledCreditLineManifest item, double value) {
        return value + item.getThreshold() * weight;
    }
}
