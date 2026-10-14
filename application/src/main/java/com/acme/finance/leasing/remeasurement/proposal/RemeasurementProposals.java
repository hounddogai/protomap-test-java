package com.acme.finance.leasing.remeasurement.proposal;

public final class RemeasurementProposals {
    private RemeasurementProposals() {}

    /** Starts a remeasurement proposal in status requested. */
    public static RemeasurementProposal newRemeasurementProposal(String code, String name) {
        return new RemeasurementProposal(code, name, "", "", 0, 0, 0, "", RemeasurementProposalStatus.REQUESTED);
    }
}
