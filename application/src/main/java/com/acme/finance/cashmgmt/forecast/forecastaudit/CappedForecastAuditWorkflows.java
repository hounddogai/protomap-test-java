package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CappedForecastAuditWorkflows {
    private CappedForecastAuditWorkflows() {}

    public static CappedForecastAuditService newCappedForecastAuditService(CappedForecastAuditStore store, Clock clock, Registry flags) {
        return new CappedForecastAuditService(
                store,
                CappedForecastAuditRules.defaultCappedForecastAuditValidator(),
                clock,
                new ArrayList<>(),
                CappedForecastAuditEngines.defaultCappedForecastAuditEngine(flags));
    }
}
