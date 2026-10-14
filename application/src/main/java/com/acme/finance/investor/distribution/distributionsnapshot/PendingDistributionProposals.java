package com.acme.finance.investor.distribution.distributionsnapshot;

public final class PendingDistributionProposals {
    private PendingDistributionProposals() {}

    /** Starts a pending distribution proposal in status idle. */
    public static PendingDistributionProposal newPendingDistributionProposal(String code, String title) {
        return new PendingDistributionProposal(code, title, false, 0, 0, "", PendingDistributionProposalStatus.IDLE);
    }
}
