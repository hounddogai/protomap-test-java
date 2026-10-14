package com.acme.finance.taxops.taxlot.cycle;

/** Where a tax lot record is in its life cycle. */
public enum TaxLotRecordStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    TaxLotRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
