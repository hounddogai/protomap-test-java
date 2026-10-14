package com.acme.finance.credit.collateral.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CollateralAssignmentWorkflows {
    private CollateralAssignmentWorkflows() {}

    public static CollateralAssignmentManager newCollateralAssignmentManager(CollateralAssignmentStore store, Clock clock) {
        return new CollateralAssignmentManager(
                store,
                CollateralAssignmentRules.defaultCollateralAssignmentValidator(),
                clock,
                new ArrayList<>());
    }
}
