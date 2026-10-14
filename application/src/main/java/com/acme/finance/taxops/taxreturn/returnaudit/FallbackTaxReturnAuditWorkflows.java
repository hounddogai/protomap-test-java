package com.acme.finance.taxops.taxreturn.returnaudit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackTaxReturnAuditWorkflows {
    private FallbackTaxReturnAuditWorkflows() {}

    public static FallbackTaxReturnAuditService newFallbackTaxReturnAuditService(FallbackTaxReturnAuditStore store, Clock clock) {
        return new FallbackTaxReturnAuditService(
                store,
                FallbackTaxReturnAuditRules.defaultFallbackTaxReturnAuditValidator(),
                clock,
                new ArrayList<>());
    }
}
