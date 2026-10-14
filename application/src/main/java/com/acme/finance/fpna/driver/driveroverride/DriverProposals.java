package com.acme.finance.fpna.driver.driveroverride;

public final class DriverProposals {
    private DriverProposals() {}

    /** Starts a driver proposal in status created. */
    public static DriverProposal newDriverProposal(String code, String label) {
        return new DriverProposal(code, label, 0.0, "", 0, DriverProposalStatus.CREATED);
    }
}
