package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.List;

/** A rule a capped forecast audit must pass. Check returns its problems, or none. */
public interface CappedForecastAuditRule {
    List<String> check(CappedForecastAudit item);
}
