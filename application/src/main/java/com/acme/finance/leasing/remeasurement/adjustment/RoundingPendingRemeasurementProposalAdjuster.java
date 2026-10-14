package com.acme.finance.leasing.remeasurement.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingRemeasurementProposalAdjuster(
        double step) implements PendingRemeasurementProposalModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingRemeasurementProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
