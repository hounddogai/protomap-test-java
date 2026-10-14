package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualPerformanceObligationEntryWorkflows {
    private ManualPerformanceObligationEntryWorkflows() {}

    public static ManualPerformanceObligationEntryDesk newManualPerformanceObligationEntryDesk(ManualPerformanceObligationEntryStore store, Clock clock) {
        return new ManualPerformanceObligationEntryDesk(
                store,
                ManualPerformanceObligationEntryRules.defaultManualPerformanceObligationEntryValidator(),
                clock,
                new ArrayList<>());
    }
}
