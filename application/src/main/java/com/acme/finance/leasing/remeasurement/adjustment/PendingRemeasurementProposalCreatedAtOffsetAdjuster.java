package com.acme.finance.leasing.remeasurement.adjustment;

public record PendingRemeasurementProposalCreatedAtOffsetAdjuster(
        double weight) implements PendingRemeasurementProposalModifier {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(PendingRemeasurementProposal item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
