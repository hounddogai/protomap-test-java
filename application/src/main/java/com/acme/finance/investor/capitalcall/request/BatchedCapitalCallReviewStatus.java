package com.acme.finance.investor.capitalcall.request;

/** Where a batched capital call review is in its life cycle. */
public enum BatchedCapitalCallReviewStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    BatchedCapitalCallReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
