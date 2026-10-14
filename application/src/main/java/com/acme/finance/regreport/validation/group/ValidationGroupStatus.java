package com.acme.finance.regreport.validation.group;

/** Where a validation group is in its life cycle. */
public enum ValidationGroupStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ValidationGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
