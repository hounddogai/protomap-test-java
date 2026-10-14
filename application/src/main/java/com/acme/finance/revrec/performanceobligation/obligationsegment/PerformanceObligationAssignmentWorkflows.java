package com.acme.finance.revrec.performanceobligation.obligationsegment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PerformanceObligationAssignmentWorkflows {
    private PerformanceObligationAssignmentWorkflows() {}

    public static PerformanceObligationAssignmentWorkflow newPerformanceObligationAssignmentWorkflow(PerformanceObligationAssignmentStore store, Clock clock) {
        return new PerformanceObligationAssignmentWorkflow(
                store,
                PerformanceObligationAssignmentRules.defaultPerformanceObligationAssignmentValidator(),
                clock,
                new ArrayList<>(),
                PerformanceObligationAssignmentEngines.defaultPerformanceObligationAssignmentEngine());
    }
}
