package com.acme.finance.credit.rating.metric;

/** Where a legacy rating proposal is in its life cycle. */
public enum LegacyRatingProposalStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LegacyRatingProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
