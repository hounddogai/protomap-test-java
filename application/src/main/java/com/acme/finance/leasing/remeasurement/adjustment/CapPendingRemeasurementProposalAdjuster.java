package com.acme.finance.leasing.remeasurement.adjustment;

public record CapPendingRemeasurementProposalAdjuster(double cap) implements PendingRemeasurementProposalModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingRemeasurementProposal item, double value) {
        return Math.min(value, cap);
    }
}
