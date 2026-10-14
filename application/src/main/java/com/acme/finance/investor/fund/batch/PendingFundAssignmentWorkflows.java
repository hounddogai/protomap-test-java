package com.acme.finance.investor.fund.batch;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PendingFundAssignmentWorkflows {
    private PendingFundAssignmentWorkflows() {}

    public static PendingFundAssignmentManager newPendingFundAssignmentManager(PendingFundAssignmentStore store, Clock clock, Registry flags) {
        return new PendingFundAssignmentManager(
                store,
                PendingFundAssignmentRules.defaultPendingFundAssignmentValidator(),
                clock,
                new ArrayList<>(),
                PendingFundAssignmentEngines.defaultPendingFundAssignmentEngine(flags));
    }
}
