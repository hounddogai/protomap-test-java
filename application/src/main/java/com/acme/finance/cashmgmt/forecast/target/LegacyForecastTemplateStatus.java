package com.acme.finance.cashmgmt.forecast.target;

/** Where a legacy forecast template is in its life cycle. */
public enum LegacyForecastTemplateStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LegacyForecastTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
