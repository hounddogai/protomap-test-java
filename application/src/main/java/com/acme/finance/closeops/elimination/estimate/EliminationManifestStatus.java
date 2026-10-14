package com.acme.finance.closeops.elimination.estimate;

/** Where a elimination manifest is in its life cycle. */
public enum EliminationManifestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    EliminationManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
