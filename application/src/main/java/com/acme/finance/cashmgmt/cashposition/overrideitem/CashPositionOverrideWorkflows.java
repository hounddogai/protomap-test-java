package com.acme.finance.cashmgmt.cashposition.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CashPositionOverrideWorkflows {
    private CashPositionOverrideWorkflows() {}

    public static CashPositionOverrideManager newCashPositionOverrideManager(CashPositionOverrideStore store, Clock clock) {
        return new CashPositionOverrideManager(
                store,
                CashPositionOverrideRules.defaultCashPositionOverrideValidator(),
                clock,
                new ArrayList<>());
    }
}
