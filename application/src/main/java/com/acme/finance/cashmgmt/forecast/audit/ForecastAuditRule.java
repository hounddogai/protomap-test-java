package com.acme.finance.cashmgmt.forecast.audit;

import java.util.List;

/** A rule a forecast audit must pass. Check returns its problems, or none. */
public interface ForecastAuditRule {
    List<String> check(ForecastAudit item);
}
