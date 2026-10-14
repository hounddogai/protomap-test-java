package com.acme.finance.closeops.periodclose.forecast;

/** Where a seasonal period close template is in its life cycle. */
public enum SeasonalPeriodCloseTemplateStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SeasonalPeriodCloseTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
