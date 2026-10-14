package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackPurchaseCardPolicyWorkflows {
    private FallbackPurchaseCardPolicyWorkflows() {}

    public static FallbackPurchaseCardPolicyDesk newFallbackPurchaseCardPolicyDesk(FallbackPurchaseCardPolicyStore store, Clock clock, Registry flags) {
        return new FallbackPurchaseCardPolicyDesk(
                store,
                FallbackPurchaseCardPolicyRules.defaultFallbackPurchaseCardPolicyValidator(),
                clock,
                new ArrayList<>(),
                FallbackPurchaseCardPolicyEngines.defaultFallbackPurchaseCardPolicyEngine(flags));
    }
}
