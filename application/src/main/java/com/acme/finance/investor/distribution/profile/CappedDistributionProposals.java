package com.acme.finance.investor.distribution.profile;

public final class CappedDistributionProposals {
    private CappedDistributionProposals() {}

    /** Starts a capped distribution proposal in status planned. */
    public static CappedDistributionProposal newCappedDistributionProposal(String code, String title) {
        return new CappedDistributionProposal(
                code,
                title,
                "",
                "",
                0,
                0.0,
                0.0,
                "",
                CappedDistributionProposalStatus.PLANNED);
    }
}
