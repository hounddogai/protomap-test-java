package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

/** Where a rolling statutory return audit is in its life cycle. */
public enum RollingStatutoryReturnAuditStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RollingStatutoryReturnAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
