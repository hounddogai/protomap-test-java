package com.acme.finance.cashmgmt.cashposition.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CashPositionSlotWorkflows {
    private CashPositionSlotWorkflows() {}

    public static CashPositionSlotManager newCashPositionSlotManager(CashPositionSlotStore store, Clock clock) {
        return new CashPositionSlotManager(
                store,
                CashPositionSlotRules.defaultCashPositionSlotValidator(),
                clock,
                new ArrayList<>(),
                CashPositionSlotEngines.defaultCashPositionSlotEngine());
    }
}
