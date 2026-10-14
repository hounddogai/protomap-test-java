package com.acme.finance.revrec.billing.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BillingBundleWorkflows {
    private BillingBundleWorkflows() {}

    public static BillingBundleDesk newBillingBundleDesk(BillingBundleStore store, Clock clock) {
        return new BillingBundleDesk(
                store,
                BillingBundleRules.defaultBillingBundleValidator(),
                clock,
                new ArrayList<>(),
                BillingBundleEngines.defaultBillingBundleEngine());
    }
}
