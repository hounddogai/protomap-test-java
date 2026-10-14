package com.acme.finance.credit.creditline.segment;

/** Where a regional credit line slot is in its life cycle. */
public enum RegionalCreditLineSlotStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RegionalCreditLineSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
