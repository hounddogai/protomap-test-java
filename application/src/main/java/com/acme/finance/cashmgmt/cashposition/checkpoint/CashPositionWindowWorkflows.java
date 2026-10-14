package com.acme.finance.cashmgmt.cashposition.checkpoint;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CashPositionWindowWorkflows {
    private CashPositionWindowWorkflows() {}

    public static CashPositionWindowDesk newCashPositionWindowDesk(CashPositionWindowStore store, Clock clock, Registry flags) {
        return new CashPositionWindowDesk(
                store,
                CashPositionWindowRules.defaultCashPositionWindowValidator(),
                clock,
                new ArrayList<>(),
                CashPositionWindowEngines.defaultCashPositionWindowEngine(flags));
    }
}
