package com.acme.finance.revrec.standaloneprice.pricequota;

/** Where a regional standalone price summary is in its life cycle. */
public enum RegionalStandalonePriceSummaryStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RegionalStandalonePriceSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
