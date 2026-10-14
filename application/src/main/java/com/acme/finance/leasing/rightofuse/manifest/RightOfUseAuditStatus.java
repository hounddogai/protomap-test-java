package com.acme.finance.leasing.rightofuse.manifest;

/** Where a right of use audit is in its life cycle. */
public enum RightOfUseAuditStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RightOfUseAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
