package com.acme.finance.investor.distribution.claim;

public final class DistributionProposals {
    private DistributionProposals() {}

    /** Starts a distribution proposal in status idle. */
    public static DistributionProposal newDistributionProposal(String code, String name) {
        return new DistributionProposal(code, name, "", 0, 0.0, "", 0, "", false, DistributionProposalStatus.IDLE);
    }
}
