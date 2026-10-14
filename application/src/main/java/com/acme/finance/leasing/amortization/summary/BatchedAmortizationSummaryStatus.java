package com.acme.finance.leasing.amortization.summary;

/** Where a batched amortization summary is in its life cycle. */
public enum BatchedAmortizationSummaryStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BatchedAmortizationSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
