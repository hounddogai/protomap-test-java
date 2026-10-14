package com.acme.finance.spendctl.purchasecard.review;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PurchaseCardAllocationWorkflows {
    private PurchaseCardAllocationWorkflows() {}

    public static PurchaseCardAllocationCoordinator newPurchaseCardAllocationCoordinator(PurchaseCardAllocationStore store, Clock clock, Registry flags) {
        return new PurchaseCardAllocationCoordinator(
                store,
                PurchaseCardAllocationRules.defaultPurchaseCardAllocationValidator(),
                clock,
                new ArrayList<>(),
                PurchaseCardAllocationEngines.defaultPurchaseCardAllocationEngine(flags));
    }
}
