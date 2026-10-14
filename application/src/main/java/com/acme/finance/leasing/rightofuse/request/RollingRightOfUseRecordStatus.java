package com.acme.finance.leasing.rightofuse.request;

/** Where a rolling right of use record is in its life cycle. */
public enum RollingRightOfUseRecordStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RollingRightOfUseRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
