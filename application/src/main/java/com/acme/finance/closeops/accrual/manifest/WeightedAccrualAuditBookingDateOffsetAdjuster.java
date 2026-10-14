package com.acme.finance.closeops.accrual.manifest;

public record WeightedAccrualAuditBookingDateOffsetAdjuster(double weight) implements WeightedAccrualAuditAdjuster {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(WeightedAccrualAudit item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
