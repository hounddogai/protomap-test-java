package com.acme.finance.spendctl.purchasecard.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PurchaseCardTierWorkflows {
    private PurchaseCardTierWorkflows() {}

    public static PurchaseCardTierWorkflow newPurchaseCardTierWorkflow(PurchaseCardTierStore store, Clock clock) {
        return new PurchaseCardTierWorkflow(
                store,
                PurchaseCardTierRules.defaultPurchaseCardTierValidator(),
                clock,
                new ArrayList<>());
    }
}
