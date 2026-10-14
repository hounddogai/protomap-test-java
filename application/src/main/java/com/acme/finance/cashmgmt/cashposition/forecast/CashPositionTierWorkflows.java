package com.acme.finance.cashmgmt.cashposition.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CashPositionTierWorkflows {
    private CashPositionTierWorkflows() {}

    public static CashPositionTierDesk newCashPositionTierDesk(CashPositionTierStore store, Clock clock) {
        return new CashPositionTierDesk(
                store,
                CashPositionTierRules.defaultCashPositionTierValidator(),
                clock,
                new ArrayList<>(),
                CashPositionTierEngines.defaultCashPositionTierEngine());
    }
}
