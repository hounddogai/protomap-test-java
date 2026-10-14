package com.acme.finance.investor.fund.proposal;

public final class PrimaryFundProposals {
    private PrimaryFundProposals() {}

    /** Starts a primary fund proposal in status created. */
    public static PrimaryFundProposal newPrimaryFundProposal(String code, String title) {
        return new PrimaryFundProposal(code, title, false, "", "", "", 0, PrimaryFundProposalStatus.CREATED);
    }
}
