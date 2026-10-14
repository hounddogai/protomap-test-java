package com.acme.finance.revrec.performanceobligation.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PerformanceObligationAdjustmentWorkflows {
    private PerformanceObligationAdjustmentWorkflows() {}

    public static PerformanceObligationAdjustmentDesk newPerformanceObligationAdjustmentDesk(PerformanceObligationAdjustmentStore store, Clock clock) {
        return new PerformanceObligationAdjustmentDesk(
                store,
                PerformanceObligationAdjustmentRules.defaultPerformanceObligationAdjustmentValidator(),
                clock,
                new ArrayList<>());
    }
}
