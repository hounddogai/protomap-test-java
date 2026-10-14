package com.acme.finance.regreport.filing.filingbaseline;

/** Where a capped filing batch is in its life cycle. */
public enum CappedFilingBatchStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CappedFilingBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
