package com.acme.finance.leasing.remeasurement.adjustment;

public record MinimumPendingRemeasurementProposalAdjuster(
        double minimum) implements PendingRemeasurementProposalModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingRemeasurementProposal item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
