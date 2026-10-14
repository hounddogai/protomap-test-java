package com.acme.finance.credit.creditline.proposal;

/** Where a rolling credit line proposal is in its life cycle. */
public enum RollingCreditLineProposalStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RollingCreditLineProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
