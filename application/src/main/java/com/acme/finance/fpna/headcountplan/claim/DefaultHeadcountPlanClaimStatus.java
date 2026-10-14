package com.acme.finance.fpna.headcountplan.claim;

/** Where a default headcount plan claim is in its life cycle. */
public enum DefaultHeadcountPlanClaimStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    DefaultHeadcountPlanClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
