package com.acme.finance.leasing.remeasurement.adjustment;

public final class PendingRemeasurementProposals {
    private PendingRemeasurementProposals() {}

    /** Starts a pending remeasurement proposal in status proposed. */
    public static PendingRemeasurementProposal newPendingRemeasurementProposal(String code, String title) {
        return new PendingRemeasurementProposal(
                code,
                title,
                0,
                0,
                0.0,
                0,
                "",
                PendingRemeasurementProposalStatus.PROPOSED);
    }
}
