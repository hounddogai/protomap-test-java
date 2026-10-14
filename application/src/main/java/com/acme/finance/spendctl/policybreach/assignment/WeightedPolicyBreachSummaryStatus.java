package com.acme.finance.spendctl.policybreach.assignment;

/** Where a weighted policy breach summary is in its life cycle. */
public enum WeightedPolicyBreachSummaryStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WeightedPolicyBreachSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
