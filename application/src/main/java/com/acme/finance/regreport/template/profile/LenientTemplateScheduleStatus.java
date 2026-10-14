package com.acme.finance.regreport.template.profile;

/** Where a lenient template schedule is in its life cycle. */
public enum LenientTemplateScheduleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LenientTemplateScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
