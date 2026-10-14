package com.acme.finance.leasing.amortization.amortizationoverride;

/** Where a amortization summary is in its life cycle. */
public enum AmortizationSummaryStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    AmortizationSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
