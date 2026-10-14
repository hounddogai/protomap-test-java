package com.acme.finance.fpna.driver.driveroverride;

/** Where a tiered driver override is in its life cycle. */
public enum TieredDriverOverrideStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    TieredDriverOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
