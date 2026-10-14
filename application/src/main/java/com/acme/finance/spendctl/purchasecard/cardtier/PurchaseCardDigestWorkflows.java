package com.acme.finance.spendctl.purchasecard.cardtier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PurchaseCardDigestWorkflows {
    private PurchaseCardDigestWorkflows() {}

    public static PurchaseCardDigestManager newPurchaseCardDigestManager(PurchaseCardDigestStore store, Clock clock, Registry flags) {
        return new PurchaseCardDigestManager(
                store,
                PurchaseCardDigestRules.defaultPurchaseCardDigestValidator(),
                clock,
                new ArrayList<>(),
                PurchaseCardDigestEngines.defaultPurchaseCardDigestEngine(flags));
    }
}
