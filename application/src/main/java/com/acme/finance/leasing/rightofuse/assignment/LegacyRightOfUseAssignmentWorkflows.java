package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyRightOfUseAssignmentWorkflows {
    private LegacyRightOfUseAssignmentWorkflows() {}

    public static LegacyRightOfUseAssignmentManager newLegacyRightOfUseAssignmentManager(LegacyRightOfUseAssignmentStore store, Clock clock) {
        return new LegacyRightOfUseAssignmentManager(
                store,
                LegacyRightOfUseAssignmentRules.defaultLegacyRightOfUseAssignmentValidator(),
                clock,
                new ArrayList<>());
    }
}
