package com.acme.finance.investor.distribution.proposal;

/** Where a primary distribution proposal is in its life cycle. */
public enum PrimaryDistributionProposalStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PrimaryDistributionProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
