package com.acme.finance.credit.exposure.audit;

public record ExposureAuditRateOffsetAdjuster(double weight) implements ExposureAuditStep {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(ExposureAudit item, double value) {
        return value + item.getRate() * weight;
    }
}
