package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledAmortizationAssignmentWorkflows {
    private ScheduledAmortizationAssignmentWorkflows() {}

    public static ScheduledAmortizationAssignmentWorkflow newScheduledAmortizationAssignmentWorkflow(ScheduledAmortizationAssignmentStore store, Clock clock, Registry flags) {
        return new ScheduledAmortizationAssignmentWorkflow(
                store,
                ScheduledAmortizationAssignmentRules.defaultScheduledAmortizationAssignmentValidator(),
                clock,
                new ArrayList<>(),
                ScheduledAmortizationAssignmentEngines.defaultScheduledAmortizationAssignmentEngine(flags));
    }
}
