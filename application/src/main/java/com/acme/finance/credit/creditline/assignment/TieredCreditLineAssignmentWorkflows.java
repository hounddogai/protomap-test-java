package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TieredCreditLineAssignmentWorkflows {
    private TieredCreditLineAssignmentWorkflows() {}

    public static TieredCreditLineAssignmentWorkflow newTieredCreditLineAssignmentWorkflow(TieredCreditLineAssignmentStore store, Clock clock, Registry flags) {
        return new TieredCreditLineAssignmentWorkflow(
                store,
                TieredCreditLineAssignmentRules.defaultTieredCreditLineAssignmentValidator(),
                clock,
                new ArrayList<>(),
                TieredCreditLineAssignmentEngines.defaultTieredCreditLineAssignmentEngine(flags));
    }
}
