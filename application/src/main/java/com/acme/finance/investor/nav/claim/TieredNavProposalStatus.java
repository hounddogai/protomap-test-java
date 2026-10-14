package com.acme.finance.investor.nav.claim;

/** Where a tiered nav proposal is in its life cycle. */
public enum TieredNavProposalStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    TieredNavProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
