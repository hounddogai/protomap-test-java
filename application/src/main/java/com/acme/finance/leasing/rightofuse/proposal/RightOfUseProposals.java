package com.acme.finance.leasing.rightofuse.proposal;

public final class RightOfUseProposals {
    private RightOfUseProposals() {}

    /** Starts a right of use proposal in status new. */
    public static RightOfUseProposal newRightOfUseProposal(String code, String name) {
        return new RightOfUseProposal(code, name, 0.0, "", 0, "", "", 0, RightOfUseProposalStatus.NEW);
    }
}
