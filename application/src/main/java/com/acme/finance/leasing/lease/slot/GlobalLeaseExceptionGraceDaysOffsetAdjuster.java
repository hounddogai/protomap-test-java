package com.acme.finance.leasing.lease.slot;

public record GlobalLeaseExceptionGraceDaysOffsetAdjuster(double weight) implements GlobalLeaseExceptionStep {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(GlobalLeaseException item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
