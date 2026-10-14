package com.acme.finance.fpna.allocation.window;

/** Where a capped allocation draft is in its life cycle. */
public enum CappedAllocationDraftStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CappedAllocationDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
