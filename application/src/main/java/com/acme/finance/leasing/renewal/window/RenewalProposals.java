package com.acme.finance.leasing.renewal.window;

public final class RenewalProposals {
    private RenewalProposals() {}

    /** Starts a renewal proposal in status requested. */
    public static RenewalProposal newRenewalProposal(String code, String label) {
        return new RenewalProposal(code, label, 0, 0.0, "", "", 0, 0.0, 0, RenewalProposalStatus.REQUESTED);
    }
}
