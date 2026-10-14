package com.acme.finance.credit.covenant.covenanttarget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PrimaryCovenantAuditWorkflows {
    private PrimaryCovenantAuditWorkflows() {}

    public static PrimaryCovenantAuditService newPrimaryCovenantAuditService(PrimaryCovenantAuditStore store, Clock clock, Registry flags) {
        return new PrimaryCovenantAuditService(
                store,
                PrimaryCovenantAuditRules.defaultPrimaryCovenantAuditValidator(),
                clock,
                new ArrayList<>(),
                PrimaryCovenantAuditEngines.defaultPrimaryCovenantAuditEngine(flags));
    }
}
