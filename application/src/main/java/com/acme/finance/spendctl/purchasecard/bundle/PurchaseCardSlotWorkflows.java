package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PurchaseCardSlotWorkflows {
    private PurchaseCardSlotWorkflows() {}

    public static PurchaseCardSlotService newPurchaseCardSlotService(PurchaseCardSlotStore store, Clock clock) {
        return new PurchaseCardSlotService(
                store,
                PurchaseCardSlotRules.defaultPurchaseCardSlotValidator(),
                clock,
                new ArrayList<>(),
                PurchaseCardSlotEngines.defaultPurchaseCardSlotEngine());
    }
}
