package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CashPositionAssignmentWorkflows {
    private CashPositionAssignmentWorkflows() {}

    public static CashPositionAssignmentService newCashPositionAssignmentService(CashPositionAssignmentStore store, Clock clock) {
        return new CashPositionAssignmentService(
                store,
                CashPositionAssignmentRules.defaultCashPositionAssignmentValidator(),
                clock,
                new ArrayList<>(),
                CashPositionAssignmentEngines.defaultCashPositionAssignmentEngine());
    }
}
