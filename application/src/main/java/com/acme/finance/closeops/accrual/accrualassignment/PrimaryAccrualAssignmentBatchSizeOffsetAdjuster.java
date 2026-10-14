package com.acme.finance.closeops.accrual.accrualassignment;

public record PrimaryAccrualAssignmentBatchSizeOffsetAdjuster(double weight) implements PrimaryAccrualAssignmentStep {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(PrimaryAccrualAssignment item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
