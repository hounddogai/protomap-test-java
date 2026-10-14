package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PurchaseCardLedgerWorkflows {
    private PurchaseCardLedgerWorkflows() {}

    public static PurchaseCardLedgerDesk newPurchaseCardLedgerDesk(PurchaseCardLedgerStore store, Clock clock) {
        return new PurchaseCardLedgerDesk(
                store,
                PurchaseCardLedgerRules.defaultPurchaseCardLedgerValidator(),
                clock,
                new ArrayList<>(),
                PurchaseCardLedgerEngines.defaultPurchaseCardLedgerEngine());
    }
}
