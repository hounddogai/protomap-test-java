package com.acme.finance.credit.covenant.covenantrecord;

/** Where a covenant summary is in its life cycle. */
public enum CovenantSummaryStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CovenantSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
