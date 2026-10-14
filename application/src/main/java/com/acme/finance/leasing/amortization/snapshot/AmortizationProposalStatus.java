package com.acme.finance.leasing.amortization.snapshot;

/** Where a amortization proposal is in its life cycle. */
public enum AmortizationProposalStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    AmortizationProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
