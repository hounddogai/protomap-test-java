package com.acme.finance.leasing.renewal.renewalproposal;

public final class GlobalRenewalProposals {
    private GlobalRenewalProposals() {}

    /** Starts a global renewal proposal in status requested. */
    public static GlobalRenewalProposal newGlobalRenewalProposal(String code, String name) {
        return new GlobalRenewalProposal(code, name, "", "", "", 0.0, GlobalRenewalProposalStatus.REQUESTED);
    }
}
