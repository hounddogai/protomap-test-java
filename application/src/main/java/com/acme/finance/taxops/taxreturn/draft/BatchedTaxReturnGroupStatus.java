package com.acme.finance.taxops.taxreturn.draft;

/** Where a batched tax return group is in its life cycle. */
public enum BatchedTaxReturnGroupStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BatchedTaxReturnGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
