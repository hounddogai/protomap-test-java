package com.acme.finance.revrec.deferral.notice;

/** Where a strict deferral audit is in its life cycle. */
public enum StrictDeferralAuditStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    StrictDeferralAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
