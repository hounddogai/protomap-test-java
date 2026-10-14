package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.List;
import java.util.Optional;

/** Keeps capped forecast audits by code. */
public interface CappedForecastAuditStore {
    Optional<CappedForecastAudit> find(String code);

    void save(CappedForecastAudit item);

    boolean remove(String code);

    List<CappedForecastAudit> list();
}
