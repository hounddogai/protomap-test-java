package com.acme.finance.taxops.taxlot.plan;

/** Where a tax lot notice is in its life cycle. */
public enum TaxLotNoticeStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    TaxLotNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
