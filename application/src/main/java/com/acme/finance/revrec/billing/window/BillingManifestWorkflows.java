package com.acme.finance.revrec.billing.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BillingManifestWorkflows {
    private BillingManifestWorkflows() {}

    public static BillingManifestManager newBillingManifestManager(BillingManifestStore store, Clock clock) {
        return new BillingManifestManager(
                store,
                BillingManifestRules.defaultBillingManifestValidator(),
                clock,
                new ArrayList<>());
    }
}
