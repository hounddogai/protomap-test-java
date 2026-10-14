package com.acme.finance.taxops.taxlot.schedule;

/** Where a tax lot schedule is in its life cycle. */
public enum TaxLotScheduleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    TaxLotScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
