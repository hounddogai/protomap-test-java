package com.acme.finance.fpna.headcountplan.claim;

/** Where a rolling headcount plan template is in its life cycle. */
public enum RollingHeadcountPlanTemplateStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RollingHeadcountPlanTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
