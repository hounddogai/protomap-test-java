package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PurchaseCardBaselineWorkflows {
    private PurchaseCardBaselineWorkflows() {}

    public static PurchaseCardBaselineWorkflow newPurchaseCardBaselineWorkflow(PurchaseCardBaselineStore store, Clock clock) {
        return new PurchaseCardBaselineWorkflow(
                store,
                PurchaseCardBaselineRules.defaultPurchaseCardBaselineValidator(),
                clock,
                new ArrayList<>());
    }
}
