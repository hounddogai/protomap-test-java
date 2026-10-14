package com.acme.finance.cashmgmt.forecast.forecastaudit;

/** Where a capped forecast audit is in its life cycle. */
public enum CappedForecastAuditStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CappedForecastAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
