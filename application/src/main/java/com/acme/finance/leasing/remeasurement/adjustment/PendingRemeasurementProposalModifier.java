package com.acme.finance.leasing.remeasurement.adjustment;

/** One step of the pending remeasurement proposal calculation. */
public interface PendingRemeasurementProposalModifier {
    String describe();

    double adjust(PendingRemeasurementProposal item, double value);
}
