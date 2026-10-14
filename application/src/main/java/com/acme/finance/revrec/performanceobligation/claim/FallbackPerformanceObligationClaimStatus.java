package com.acme.finance.revrec.performanceobligation.claim;

/** Where a fallback performance obligation claim is in its life cycle. */
public enum FallbackPerformanceObligationClaimStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    FallbackPerformanceObligationClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
