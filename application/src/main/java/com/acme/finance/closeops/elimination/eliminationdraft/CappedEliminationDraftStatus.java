package com.acme.finance.closeops.elimination.eliminationdraft;

/** Where a capped elimination draft is in its life cycle. */
public enum CappedEliminationDraftStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CappedEliminationDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
