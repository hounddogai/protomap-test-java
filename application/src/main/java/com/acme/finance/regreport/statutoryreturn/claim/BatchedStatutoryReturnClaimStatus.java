package com.acme.finance.regreport.statutoryreturn.claim;

/** Where a batched statutory return claim is in its life cycle. */
public enum BatchedStatutoryReturnClaimStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BatchedStatutoryReturnClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
