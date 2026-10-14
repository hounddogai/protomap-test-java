package com.acme.finance.revrec.performanceobligation.template;

/** Where a performance obligation agreement is in its life cycle. */
public enum PerformanceObligationAgreementStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PerformanceObligationAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
