package com.acme.finance.closeops.elimination.entry;

/** Where a elimination entry is in its life cycle. */
public enum EliminationEntryStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    EliminationEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
