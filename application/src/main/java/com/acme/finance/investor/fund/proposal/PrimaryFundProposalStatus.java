package com.acme.finance.investor.fund.proposal;

/** Where a primary fund proposal is in its life cycle. */
public enum PrimaryFundProposalStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PrimaryFundProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
