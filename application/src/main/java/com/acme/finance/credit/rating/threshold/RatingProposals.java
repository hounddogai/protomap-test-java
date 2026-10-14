package com.acme.finance.credit.rating.threshold;

public final class RatingProposals {
    private RatingProposals() {}

    /** Starts a rating proposal in status created. */
    public static RatingProposal newRatingProposal(String code, String name) {
        return new RatingProposal(code, name, 0.0, 0.0, 0, false, false, RatingProposalStatus.CREATED);
    }
}
