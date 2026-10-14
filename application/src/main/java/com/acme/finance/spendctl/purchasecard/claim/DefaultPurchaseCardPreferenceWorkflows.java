package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultPurchaseCardPreferenceWorkflows {
    private DefaultPurchaseCardPreferenceWorkflows() {}

    public static DefaultPurchaseCardPreferenceManager newDefaultPurchaseCardPreferenceManager(DefaultPurchaseCardPreferenceStore store, Clock clock) {
        return new DefaultPurchaseCardPreferenceManager(
                store,
                DefaultPurchaseCardPreferenceRules.defaultDefaultPurchaseCardPreferenceValidator(),
                clock,
                new ArrayList<>(),
                DefaultPurchaseCardPreferenceEngines.defaultDefaultPurchaseCardPreferenceEngine());
    }
}
