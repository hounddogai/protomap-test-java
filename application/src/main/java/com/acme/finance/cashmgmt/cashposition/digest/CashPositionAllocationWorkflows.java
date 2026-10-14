package com.acme.finance.cashmgmt.cashposition.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CashPositionAllocationWorkflows {
    private CashPositionAllocationWorkflows() {}

    public static CashPositionAllocationWorkflow newCashPositionAllocationWorkflow(CashPositionAllocationStore store, Clock clock) {
        return new CashPositionAllocationWorkflow(
                store,
                CashPositionAllocationRules.defaultCashPositionAllocationValidator(),
                clock,
                new ArrayList<>(),
                CashPositionAllocationEngines.defaultCashPositionAllocationEngine());
    }
}
