package com.acme.finance.revrec.performanceobligation.mapping;

/** Where a global performance obligation agreement is in its life cycle. */
public enum GlobalPerformanceObligationAgreementStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    GlobalPerformanceObligationAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
