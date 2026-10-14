package com.acme.finance.investor.capitalcall.ledger;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LenientCapitalCallLedgerWorkflows {
    private LenientCapitalCallLedgerWorkflows() {}

    public static LenientCapitalCallLedgerWorkflow newLenientCapitalCallLedgerWorkflow(LenientCapitalCallLedgerStore store, Clock clock, Registry flags) {
        return new LenientCapitalCallLedgerWorkflow(
                store,
                LenientCapitalCallLedgerRules.defaultLenientCapitalCallLedgerValidator(),
                clock,
                new ArrayList<>(),
                LenientCapitalCallLedgerEngines.defaultLenientCapitalCallLedgerEngine(flags));
    }
}
