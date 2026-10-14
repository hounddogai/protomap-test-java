package com.acme.finance.investor.allocation.allocationwindow;

public record BatchedAllocationAgreementDurationMinutesOffsetAdjuster(
        double weight) implements BatchedAllocationAgreementModifier {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(BatchedAllocationAgreement item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
