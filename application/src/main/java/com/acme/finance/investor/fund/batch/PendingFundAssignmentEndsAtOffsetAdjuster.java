package com.acme.finance.investor.fund.batch;

public record PendingFundAssignmentEndsAtOffsetAdjuster(double weight) implements PendingFundAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(PendingFundAssignment item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
