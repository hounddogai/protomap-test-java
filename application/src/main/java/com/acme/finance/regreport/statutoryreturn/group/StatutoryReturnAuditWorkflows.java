package com.acme.finance.regreport.statutoryreturn.group;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StatutoryReturnAuditWorkflows {
    private StatutoryReturnAuditWorkflows() {}

    public static StatutoryReturnAuditService newStatutoryReturnAuditService(StatutoryReturnAuditStore store, Clock clock, Registry flags) {
        return new StatutoryReturnAuditService(
                store,
                StatutoryReturnAuditRules.defaultStatutoryReturnAuditValidator(),
                clock,
                new ArrayList<>(),
                StatutoryReturnAuditEngines.defaultStatutoryReturnAuditEngine(flags));
    }
}
