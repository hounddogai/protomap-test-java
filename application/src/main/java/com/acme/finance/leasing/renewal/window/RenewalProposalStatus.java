package com.acme.finance.leasing.renewal.window;

/** Where a renewal proposal is in its life cycle. */
public enum RenewalProposalStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RenewalProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
