package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CashPositionEntryWorkflows {
    private CashPositionEntryWorkflows() {}

    public static CashPositionEntryWorkflow newCashPositionEntryWorkflow(CashPositionEntryStore store, Clock clock, Registry flags) {
        return new CashPositionEntryWorkflow(
                store,
                CashPositionEntryRules.defaultCashPositionEntryValidator(),
                clock,
                new ArrayList<>(),
                CashPositionEntryEngines.defaultCashPositionEntryEngine(flags));
    }
}
