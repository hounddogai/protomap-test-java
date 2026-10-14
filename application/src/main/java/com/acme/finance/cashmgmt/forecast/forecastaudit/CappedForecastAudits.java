package com.acme.finance.cashmgmt.forecast.forecastaudit;

public final class CappedForecastAudits {
    private CappedForecastAudits() {}

    /** Starts a capped forecast audit in status proposed. */
    public static CappedForecastAudit newCappedForecastAudit(String code, String name) {
        return new CappedForecastAudit(code, name, 0, "", "", "", "", 0, 0.0, "", CappedForecastAuditStatus.PROPOSED);
    }
}
