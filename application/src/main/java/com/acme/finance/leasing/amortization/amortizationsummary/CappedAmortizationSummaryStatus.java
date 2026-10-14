package com.acme.finance.leasing.amortization.amortizationsummary;

/** Where a capped amortization summary is in its life cycle. */
public enum CappedAmortizationSummaryStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CappedAmortizationSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
