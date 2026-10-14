package com.acme.finance.credit.covenant.recorditem;

/** Where a legacy covenant record is in its life cycle. */
public enum LegacyCovenantRecordStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LegacyCovenantRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
