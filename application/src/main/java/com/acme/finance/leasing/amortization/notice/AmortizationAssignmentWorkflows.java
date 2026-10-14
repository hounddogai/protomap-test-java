package com.acme.finance.leasing.amortization.notice;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AmortizationAssignmentWorkflows {
    private AmortizationAssignmentWorkflows() {}

    public static AmortizationAssignmentCoordinator newAmortizationAssignmentCoordinator(AmortizationAssignmentStore store, Clock clock, Registry flags) {
        return new AmortizationAssignmentCoordinator(
                store,
                AmortizationAssignmentRules.defaultAmortizationAssignmentValidator(),
                clock,
                new ArrayList<>(),
                AmortizationAssignmentEngines.defaultAmortizationAssignmentEngine(flags));
    }
}
