package com.acme.finance.cashmgmt.forecast.forecastaudit;

/** One step of the capped forecast audit calculation. */
public interface CappedForecastAuditStep {
    String describe();

    double adjust(CappedForecastAudit item, double value);
}
