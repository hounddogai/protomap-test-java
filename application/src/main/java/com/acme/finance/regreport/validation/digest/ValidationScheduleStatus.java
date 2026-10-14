package com.acme.finance.regreport.validation.digest;

/** Where a validation schedule is in its life cycle. */
public enum ValidationScheduleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ValidationScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
