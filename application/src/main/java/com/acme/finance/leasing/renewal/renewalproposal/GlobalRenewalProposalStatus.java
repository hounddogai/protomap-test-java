package com.acme.finance.leasing.renewal.renewalproposal;

/** Where a global renewal proposal is in its life cycle. */
public enum GlobalRenewalProposalStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    GlobalRenewalProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
