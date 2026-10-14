package com.acme.finance.revrec.billing.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BillingTierWorkflows {
    private BillingTierWorkflows() {}

    public static BillingTierManager newBillingTierManager(BillingTierStore store, Clock clock) {
        return new BillingTierManager(
                store,
                BillingTierRules.defaultBillingTierValidator(),
                clock,
                new ArrayList<>(),
                BillingTierEngines.defaultBillingTierEngine());
    }
}
