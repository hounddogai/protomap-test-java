package com.acme.finance.credit.creditline.proposal;

public final class RollingCreditLineProposals {
    private RollingCreditLineProposals() {}

    /** Starts a rolling credit line proposal in status draft. */
    public static RollingCreditLineProposal newRollingCreditLineProposal(String code, String title) {
        return new RollingCreditLineProposal(
                code,
                title,
                0.0,
                0.0,
                "",
                "",
                0,
                "",
                RollingCreditLineProposalStatus.DRAFT);
    }
}
