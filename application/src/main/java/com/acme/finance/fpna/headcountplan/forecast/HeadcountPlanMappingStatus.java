package com.acme.finance.fpna.headcountplan.forecast;

/** Where a headcount plan mapping is in its life cycle. */
public enum HeadcountPlanMappingStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    HeadcountPlanMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
