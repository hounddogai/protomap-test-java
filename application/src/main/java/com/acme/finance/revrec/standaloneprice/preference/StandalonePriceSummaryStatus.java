package com.acme.finance.revrec.standaloneprice.preference;

/** Where a standalone price summary is in its life cycle. */
public enum StandalonePriceSummaryStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    StandalonePriceSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
