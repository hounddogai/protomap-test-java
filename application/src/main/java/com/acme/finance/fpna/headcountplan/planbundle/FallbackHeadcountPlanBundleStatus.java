package com.acme.finance.fpna.headcountplan.planbundle;

/** Where a fallback headcount plan bundle is in its life cycle. */
public enum FallbackHeadcountPlanBundleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    FallbackHeadcountPlanBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
