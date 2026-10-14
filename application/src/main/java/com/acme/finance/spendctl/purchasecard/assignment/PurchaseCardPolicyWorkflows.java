package com.acme.finance.spendctl.purchasecard.assignment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PurchaseCardPolicyWorkflows {
    private PurchaseCardPolicyWorkflows() {}

    public static PurchaseCardPolicyWorkflow newPurchaseCardPolicyWorkflow(PurchaseCardPolicyStore store, Clock clock, Registry flags) {
        return new PurchaseCardPolicyWorkflow(
                store,
                PurchaseCardPolicyRules.defaultPurchaseCardPolicyValidator(),
                clock,
                new ArrayList<>(),
                PurchaseCardPolicyEngines.defaultPurchaseCardPolicyEngine(flags));
    }
}
