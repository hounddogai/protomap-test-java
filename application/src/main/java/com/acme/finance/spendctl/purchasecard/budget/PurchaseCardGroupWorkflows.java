package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PurchaseCardGroupWorkflows {
    private PurchaseCardGroupWorkflows() {}

    public static PurchaseCardGroupWorkflow newPurchaseCardGroupWorkflow(PurchaseCardGroupStore store, Clock clock, Registry flags) {
        return new PurchaseCardGroupWorkflow(
                store,
                PurchaseCardGroupRules.defaultPurchaseCardGroupValidator(),
                clock,
                new ArrayList<>(),
                PurchaseCardGroupEngines.defaultPurchaseCardGroupEngine(flags));
    }
}
