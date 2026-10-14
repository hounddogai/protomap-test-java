package com.acme.finance.taxops.withholding.template;

public record FallbackWithholdingDigestRetriesOffsetAdjuster(
        double weight) implements FallbackWithholdingDigestAdjuster {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(FallbackWithholdingDigest item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
