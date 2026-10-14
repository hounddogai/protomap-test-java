package com.acme.finance.spendctl.purchasecard.cardquota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PurchaseCardTargetWorkflows {
    private PurchaseCardTargetWorkflows() {}

    public static PurchaseCardTargetManager newPurchaseCardTargetManager(PurchaseCardTargetStore store, Clock clock) {
        return new PurchaseCardTargetManager(
                store,
                PurchaseCardTargetRules.defaultPurchaseCardTargetValidator(),
                clock,
                new ArrayList<>());
    }
}
