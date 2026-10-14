package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualRightOfUseAssignmentWorkflows {
    private ManualRightOfUseAssignmentWorkflows() {}

    public static ManualRightOfUseAssignmentWorkflow newManualRightOfUseAssignmentWorkflow(ManualRightOfUseAssignmentStore store, Clock clock) {
        return new ManualRightOfUseAssignmentWorkflow(
                store,
                ManualRightOfUseAssignmentRules.defaultManualRightOfUseAssignmentValidator(),
                clock,
                new ArrayList<>(),
                ManualRightOfUseAssignmentEngines.defaultManualRightOfUseAssignmentEngine());
    }
}
