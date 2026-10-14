package com.acme.finance.regreport.validation.proposal;

/** Where a scheduled validation plan is in its life cycle. */
public enum ScheduledValidationPlanStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScheduledValidationPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
