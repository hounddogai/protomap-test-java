package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PurchaseCardWindowWorkflows {
    private PurchaseCardWindowWorkflows() {}

    public static PurchaseCardWindowWorkflow newPurchaseCardWindowWorkflow(PurchaseCardWindowStore store, Clock clock) {
        return new PurchaseCardWindowWorkflow(
                store,
                PurchaseCardWindowRules.defaultPurchaseCardWindowValidator(),
                clock,
                new ArrayList<>(),
                PurchaseCardWindowEngines.defaultPurchaseCardWindowEngine());
    }
}
