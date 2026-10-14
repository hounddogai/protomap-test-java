package com.acme.finance.credit.exposure.threshold;

public record ExposureNoticeExpiresAtOffsetAdjuster(double weight) implements ExposureNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(ExposureNotice item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
