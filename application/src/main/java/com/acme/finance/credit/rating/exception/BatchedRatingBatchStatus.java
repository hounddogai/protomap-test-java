package com.acme.finance.credit.rating.exception;

/** Where a batched rating batch is in its life cycle. */
public enum BatchedRatingBatchStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BatchedRatingBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
