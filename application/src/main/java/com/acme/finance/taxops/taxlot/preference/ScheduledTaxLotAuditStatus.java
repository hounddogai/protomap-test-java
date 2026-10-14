package com.acme.finance.taxops.taxlot.preference;

/** Where a scheduled tax lot audit is in its life cycle. */
public enum ScheduledTaxLotAuditStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ScheduledTaxLotAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
