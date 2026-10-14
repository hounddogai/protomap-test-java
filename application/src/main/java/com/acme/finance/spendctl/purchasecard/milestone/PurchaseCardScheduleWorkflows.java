package com.acme.finance.spendctl.purchasecard.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PurchaseCardScheduleWorkflows {
    private PurchaseCardScheduleWorkflows() {}

    public static PurchaseCardScheduleCoordinator newPurchaseCardScheduleCoordinator(PurchaseCardScheduleStore store, Clock clock) {
        return new PurchaseCardScheduleCoordinator(
                store,
                PurchaseCardScheduleRules.defaultPurchaseCardScheduleValidator(),
                clock,
                new ArrayList<>());
    }
}
