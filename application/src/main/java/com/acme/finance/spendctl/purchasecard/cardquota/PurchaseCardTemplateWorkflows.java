package com.acme.finance.spendctl.purchasecard.cardquota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PurchaseCardTemplateWorkflows {
    private PurchaseCardTemplateWorkflows() {}

    public static PurchaseCardTemplateDesk newPurchaseCardTemplateDesk(PurchaseCardTemplateStore store, Clock clock) {
        return new PurchaseCardTemplateDesk(
                store,
                PurchaseCardTemplateRules.defaultPurchaseCardTemplateValidator(),
                clock,
                new ArrayList<>());
    }
}
