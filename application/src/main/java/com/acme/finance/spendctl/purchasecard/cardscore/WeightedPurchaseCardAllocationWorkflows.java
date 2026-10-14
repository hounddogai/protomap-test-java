package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class WeightedPurchaseCardAllocationWorkflows {
    private WeightedPurchaseCardAllocationWorkflows() {}

    public static WeightedPurchaseCardAllocationDesk newWeightedPurchaseCardAllocationDesk(WeightedPurchaseCardAllocationStore store, Clock clock, Registry flags) {
        return new WeightedPurchaseCardAllocationDesk(
                store,
                WeightedPurchaseCardAllocationRules.defaultWeightedPurchaseCardAllocationValidator(),
                clock,
                new ArrayList<>(),
                WeightedPurchaseCardAllocationEngines.defaultWeightedPurchaseCardAllocationEngine(flags));
    }
}
