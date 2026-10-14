package com.acme.finance.investor.fund.summary;

public final class FundProposals {
    private FundProposals() {}

    /** Starts a fund proposal in status idle. */
    public static FundProposal newFundProposal(String code, String name) {
        return new FundProposal(code, name, 0, 0.0, 0.0, "", "", false, 0.0, FundProposalStatus.IDLE);
    }
}
