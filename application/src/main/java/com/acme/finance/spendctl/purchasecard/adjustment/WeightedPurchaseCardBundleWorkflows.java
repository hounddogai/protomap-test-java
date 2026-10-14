package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedPurchaseCardBundleWorkflows {
    private WeightedPurchaseCardBundleWorkflows() {}

    public static WeightedPurchaseCardBundleCoordinator newWeightedPurchaseCardBundleCoordinator(WeightedPurchaseCardBundleStore store, Clock clock) {
        return new WeightedPurchaseCardBundleCoordinator(
                store,
                WeightedPurchaseCardBundleRules.defaultWeightedPurchaseCardBundleValidator(),
                clock,
                new ArrayList<>());
    }
}
