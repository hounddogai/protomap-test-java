package com.acme.finance.fpna.driver.driveroverride;

/** Where a driver proposal is in its life cycle. */
public enum DriverProposalStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DriverProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
