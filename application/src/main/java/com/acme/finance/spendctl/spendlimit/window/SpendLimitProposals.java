package com.acme.finance.spendctl.spendlimit.window;

public final class SpendLimitProposals {
    private SpendLimitProposals() {}

    /** Starts a spend limit proposal in status idle. */
    public static SpendLimitProposal newSpendLimitProposal(String code, String name) {
        return new SpendLimitProposal(code, name, 0, "", 0, 0.0, "", 0, 0.0, "", SpendLimitProposalStatus.IDLE);
    }
}
