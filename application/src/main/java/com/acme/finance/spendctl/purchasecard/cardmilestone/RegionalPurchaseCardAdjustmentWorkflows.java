package com.acme.finance.spendctl.purchasecard.cardmilestone;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RegionalPurchaseCardAdjustmentWorkflows {
    private RegionalPurchaseCardAdjustmentWorkflows() {}

    public static RegionalPurchaseCardAdjustmentCoordinator newRegionalPurchaseCardAdjustmentCoordinator(RegionalPurchaseCardAdjustmentStore store, Clock clock, Registry flags) {
        return new RegionalPurchaseCardAdjustmentCoordinator(
                store,
                RegionalPurchaseCardAdjustmentRules.defaultRegionalPurchaseCardAdjustmentValidator(),
                clock,
                new ArrayList<>(),
                RegionalPurchaseCardAdjustmentEngines.defaultRegionalPurchaseCardAdjustmentEngine(flags));
    }
}
