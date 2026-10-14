package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CashPositionAdjustmentWorkflows {
    private CashPositionAdjustmentWorkflows() {}

    public static CashPositionAdjustmentService newCashPositionAdjustmentService(CashPositionAdjustmentStore store, Clock clock, Registry flags) {
        return new CashPositionAdjustmentService(
                store,
                CashPositionAdjustmentRules.defaultCashPositionAdjustmentValidator(),
                clock,
                new ArrayList<>(),
                CashPositionAdjustmentEngines.defaultCashPositionAdjustmentEngine(flags));
    }
}
