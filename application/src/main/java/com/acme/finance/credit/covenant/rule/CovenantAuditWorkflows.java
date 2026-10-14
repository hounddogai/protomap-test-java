package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CovenantAuditWorkflows {
    private CovenantAuditWorkflows() {}

    public static CovenantAuditDesk newCovenantAuditDesk(CovenantAuditStore store, Clock clock, Registry flags) {
        return new CovenantAuditDesk(
                store,
                CovenantAuditRules.defaultCovenantAuditValidator(),
                clock,
                new ArrayList<>(),
                CovenantAuditEngines.defaultCovenantAuditEngine(flags));
    }
}
