package com.acme.finance.closeops.consolidation.quota;

/** Where a consolidation summary is in its life cycle. */
public enum ConsolidationSummaryStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ConsolidationSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
