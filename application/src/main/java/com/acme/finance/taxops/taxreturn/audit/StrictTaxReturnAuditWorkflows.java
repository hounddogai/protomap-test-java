package com.acme.finance.taxops.taxreturn.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictTaxReturnAuditWorkflows {
    private StrictTaxReturnAuditWorkflows() {}

    public static StrictTaxReturnAuditService newStrictTaxReturnAuditService(StrictTaxReturnAuditStore store, Clock clock) {
        return new StrictTaxReturnAuditService(
                store,
                StrictTaxReturnAuditRules.defaultStrictTaxReturnAuditValidator(),
                clock,
                new ArrayList<>());
    }
}
