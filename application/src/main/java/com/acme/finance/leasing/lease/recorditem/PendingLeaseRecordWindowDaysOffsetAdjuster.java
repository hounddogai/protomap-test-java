package com.acme.finance.leasing.lease.recorditem;

public record PendingLeaseRecordWindowDaysOffsetAdjuster(double weight) implements PendingLeaseRecordStep {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(PendingLeaseRecord item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
