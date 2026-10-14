package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ManualPurchaseCardSlotWorkflows {
    private ManualPurchaseCardSlotWorkflows() {}

    public static ManualPurchaseCardSlotWorkflow newManualPurchaseCardSlotWorkflow(ManualPurchaseCardSlotStore store, Clock clock, Registry flags) {
        return new ManualPurchaseCardSlotWorkflow(
                store,
                ManualPurchaseCardSlotRules.defaultManualPurchaseCardSlotValidator(),
                clock,
                new ArrayList<>(),
                ManualPurchaseCardSlotEngines.defaultManualPurchaseCardSlotEngine(flags));
    }
}
