package com.acme.finance.revrec.billing.billingdigest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BillingAuditWorkflows {
    private BillingAuditWorkflows() {}

    public static BillingAuditManager newBillingAuditManager(BillingAuditStore store, Clock clock, Registry flags) {
        return new BillingAuditManager(
                store,
                BillingAuditRules.defaultBillingAuditValidator(),
                clock,
                new ArrayList<>(),
                BillingAuditEngines.defaultBillingAuditEngine(flags));
    }
}
