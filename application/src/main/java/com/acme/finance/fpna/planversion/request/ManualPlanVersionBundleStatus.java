package com.acme.finance.fpna.planversion.request;

/** Where a manual plan version bundle is in its life cycle. */
public enum ManualPlanVersionBundleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ManualPlanVersionBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
