package com.acme.finance.credit.exposure.segment;

/** Where a regional exposure manifest is in its life cycle. */
public enum RegionalExposureManifestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RegionalExposureManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
