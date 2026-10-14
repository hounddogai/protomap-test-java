package com.acme.finance.cashmgmt.forecast.audit;

public final class ForecastAudits {
    private ForecastAudits() {}

    /** Starts a forecast audit in status open. */
    public static ForecastAudit newForecastAudit(String code, String title) {
        return new ForecastAudit(code, title, "", "", 0, "", 0.0, 0, 0.0, ForecastAuditStatus.OPEN);
    }
}
