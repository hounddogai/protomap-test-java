package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxReturnAuditWorkflows {
    private TaxReturnAuditWorkflows() {}

    public static TaxReturnAuditManager newTaxReturnAuditManager(TaxReturnAuditStore store, Clock clock) {
        return new TaxReturnAuditManager(
                store,
                TaxReturnAuditRules.defaultTaxReturnAuditValidator(),
                clock,
                new ArrayList<>(),
                TaxReturnAuditEngines.defaultTaxReturnAuditEngine());
    }
}
