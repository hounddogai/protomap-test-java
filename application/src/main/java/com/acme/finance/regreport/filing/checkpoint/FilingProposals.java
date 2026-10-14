package com.acme.finance.regreport.filing.checkpoint;

public final class FilingProposals {
    private FilingProposals() {}

    /** Starts a filing proposal in status proposed. */
    public static FilingProposal newFilingProposal(String code, String name) {
        return new FilingProposal(code, name, 0.0, false, 0.0, 0, 0.0, 0, FilingProposalStatus.PROPOSED);
    }
}
