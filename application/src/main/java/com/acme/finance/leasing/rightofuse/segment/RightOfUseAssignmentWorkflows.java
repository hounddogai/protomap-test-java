package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RightOfUseAssignmentWorkflows {
    private RightOfUseAssignmentWorkflows() {}

    public static RightOfUseAssignmentManager newRightOfUseAssignmentManager(RightOfUseAssignmentStore store, Clock clock, Registry flags) {
        return new RightOfUseAssignmentManager(
                store,
                RightOfUseAssignmentRules.defaultRightOfUseAssignmentValidator(),
                clock,
                new ArrayList<>(),
                RightOfUseAssignmentEngines.defaultRightOfUseAssignmentEngine(flags));
    }
}
