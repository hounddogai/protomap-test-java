package com.acme.finance.taxops.taxreturn.preference;

/** Where a tax return proposal is in its life cycle. */
public enum TaxReturnProposalStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TaxReturnProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
