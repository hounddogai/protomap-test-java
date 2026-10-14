package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StrictPurchaseCardScheduleWorkflows {
    private StrictPurchaseCardScheduleWorkflows() {}

    public static StrictPurchaseCardScheduleCoordinator newStrictPurchaseCardScheduleCoordinator(StrictPurchaseCardScheduleStore store, Clock clock, Registry flags) {
        return new StrictPurchaseCardScheduleCoordinator(
                store,
                StrictPurchaseCardScheduleRules.defaultStrictPurchaseCardScheduleValidator(),
                clock,
                new ArrayList<>(),
                StrictPurchaseCardScheduleEngines.defaultStrictPurchaseCardScheduleEngine(flags));
    }
}
