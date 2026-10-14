package com.acme.finance.credit.rating.metric;

public final class LegacyRatingProposals {
    private LegacyRatingProposals() {}

    /** Starts a legacy rating proposal in status requested. */
    public static LegacyRatingProposal newLegacyRatingProposal(String code, String name) {
        return new LegacyRatingProposal(code, name, "", "", 0.0, LegacyRatingProposalStatus.REQUESTED);
    }
}
