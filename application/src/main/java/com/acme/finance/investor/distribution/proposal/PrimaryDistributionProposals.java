package com.acme.finance.investor.distribution.proposal;

public final class PrimaryDistributionProposals {
    private PrimaryDistributionProposals() {}

    /** Starts a primary distribution proposal in status requested. */
    public static PrimaryDistributionProposal newPrimaryDistributionProposal(String code, String title) {
        return new PrimaryDistributionProposal(
                code,
                title,
                0,
                0.0,
                0.0,
                "",
                PrimaryDistributionProposalStatus.REQUESTED);
    }
}
