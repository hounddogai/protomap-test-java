package com.acme.finance.regreport.statutoryreturn.snapshot;

/** Where a statutory return summary is in its life cycle. */
public enum StatutoryReturnSummaryStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StatutoryReturnSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
