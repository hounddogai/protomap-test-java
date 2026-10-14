package com.acme.finance.credit.covenant.target;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CovenantLedgerWorkflows {
    private CovenantLedgerWorkflows() {}

    public static CovenantLedgerService newCovenantLedgerService(CovenantLedgerStore store, Clock clock) {
        return new CovenantLedgerService(
                store,
                CovenantLedgerRules.defaultCovenantLedgerValidator(),
                clock,
                new ArrayList<>());
    }
}
