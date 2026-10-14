package com.acme.finance.leasing.remeasurement.adjustment;

public record PercentPendingRemeasurementProposalAdjuster(
        double percent) implements PendingRemeasurementProposalModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingRemeasurementProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
