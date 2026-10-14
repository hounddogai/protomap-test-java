package com.acme.finance.credit.exposure.claim;

public record ExposureQuotaGraceDaysOffsetAdjuster(double weight) implements ExposureQuotaModifier {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(ExposureQuota item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
