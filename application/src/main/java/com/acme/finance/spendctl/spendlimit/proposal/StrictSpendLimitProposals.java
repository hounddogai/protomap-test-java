package com.acme.finance.spendctl.spendlimit.proposal;

public final class StrictSpendLimitProposals {
    private StrictSpendLimitProposals() {}

    /** Starts a strict spend limit proposal in status proposed. */
    public static StrictSpendLimitProposal newStrictSpendLimitProposal(String code, String title) {
        return new StrictSpendLimitProposal(
                code,
                title,
                "",
                "",
                "",
                0.0,
                "",
                0.0,
                false,
                0.0,
                0.0,
                StrictSpendLimitProposalStatus.PROPOSED);
    }
}
