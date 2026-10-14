package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PerformanceObligationQuotaWorkflows {
    private PerformanceObligationQuotaWorkflows() {}

    public static PerformanceObligationQuotaManager newPerformanceObligationQuotaManager(PerformanceObligationQuotaStore store, Clock clock) {
        return new PerformanceObligationQuotaManager(
                store,
                PerformanceObligationQuotaRules.defaultPerformanceObligationQuotaValidator(),
                clock,
                new ArrayList<>());
    }
}
