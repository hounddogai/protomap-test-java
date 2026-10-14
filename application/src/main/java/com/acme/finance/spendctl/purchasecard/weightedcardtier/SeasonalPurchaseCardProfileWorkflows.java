package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalPurchaseCardProfileWorkflows {
    private SeasonalPurchaseCardProfileWorkflows() {}

    public static SeasonalPurchaseCardProfileWorkflow newSeasonalPurchaseCardProfileWorkflow(SeasonalPurchaseCardProfileStore store, Clock clock) {
        return new SeasonalPurchaseCardProfileWorkflow(
                store,
                SeasonalPurchaseCardProfileRules.defaultSeasonalPurchaseCardProfileValidator(),
                clock,
                new ArrayList<>());
    }
}
