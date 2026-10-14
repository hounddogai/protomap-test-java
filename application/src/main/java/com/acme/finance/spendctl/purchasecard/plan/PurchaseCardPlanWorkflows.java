package com.acme.finance.spendctl.purchasecard.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PurchaseCardPlanWorkflows {
    private PurchaseCardPlanWorkflows() {}

    public static PurchaseCardPlanWorkflow newPurchaseCardPlanWorkflow(PurchaseCardPlanStore store, Clock clock) {
        return new PurchaseCardPlanWorkflow(
                store,
                PurchaseCardPlanRules.defaultPurchaseCardPlanValidator(),
                clock,
                new ArrayList<>());
    }
}
