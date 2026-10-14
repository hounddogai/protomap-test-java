package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledPurchaseCardBundleWorkflows {
    private ScheduledPurchaseCardBundleWorkflows() {}

    public static ScheduledPurchaseCardBundleManager newScheduledPurchaseCardBundleManager(ScheduledPurchaseCardBundleStore store, Clock clock) {
        return new ScheduledPurchaseCardBundleManager(
                store,
                ScheduledPurchaseCardBundleRules.defaultScheduledPurchaseCardBundleValidator(),
                clock,
                new ArrayList<>(),
                ScheduledPurchaseCardBundleEngines.defaultScheduledPurchaseCardBundleEngine());
    }
}
