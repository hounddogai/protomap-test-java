package com.acme.finance.revrec.billing.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BillingLedgerWorkflows {
    private BillingLedgerWorkflows() {}

    public static BillingLedgerManager newBillingLedgerManager(BillingLedgerStore store, Clock clock) {
        return new BillingLedgerManager(
                store,
                BillingLedgerRules.defaultBillingLedgerValidator(),
                clock,
                new ArrayList<>(),
                BillingLedgerEngines.defaultBillingLedgerEngine());
    }
}
