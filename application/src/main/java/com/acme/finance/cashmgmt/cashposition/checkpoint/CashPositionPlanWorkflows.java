package com.acme.finance.cashmgmt.cashposition.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CashPositionPlanWorkflows {
    private CashPositionPlanWorkflows() {}

    public static CashPositionPlanService newCashPositionPlanService(CashPositionPlanStore store, Clock clock) {
        return new CashPositionPlanService(
                store,
                CashPositionPlanRules.defaultCashPositionPlanValidator(),
                clock,
                new ArrayList<>());
    }
}
