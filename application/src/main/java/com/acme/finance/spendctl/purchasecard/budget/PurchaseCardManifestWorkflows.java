package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PurchaseCardManifestWorkflows {
    private PurchaseCardManifestWorkflows() {}

    public static PurchaseCardManifestCoordinator newPurchaseCardManifestCoordinator(PurchaseCardManifestStore store, Clock clock, Registry flags) {
        return new PurchaseCardManifestCoordinator(
                store,
                PurchaseCardManifestRules.defaultPurchaseCardManifestValidator(),
                clock,
                new ArrayList<>(),
                PurchaseCardManifestEngines.defaultPurchaseCardManifestEngine(flags));
    }
}
