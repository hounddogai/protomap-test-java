package com.acme.finance.closeops.consolidation.digest;

/** Where a consolidation digest is in its life cycle. */
public enum ConsolidationDigestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ConsolidationDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
