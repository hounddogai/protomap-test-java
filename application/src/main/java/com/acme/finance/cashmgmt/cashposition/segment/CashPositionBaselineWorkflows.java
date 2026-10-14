package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CashPositionBaselineWorkflows {
    private CashPositionBaselineWorkflows() {}

    public static CashPositionBaselineDesk newCashPositionBaselineDesk(CashPositionBaselineStore store, Clock clock, Registry flags) {
        return new CashPositionBaselineDesk(
                store,
                CashPositionBaselineRules.defaultCashPositionBaselineValidator(),
                clock,
                new ArrayList<>(),
                CashPositionBaselineEngines.defaultCashPositionBaselineEngine(flags));
    }
}
