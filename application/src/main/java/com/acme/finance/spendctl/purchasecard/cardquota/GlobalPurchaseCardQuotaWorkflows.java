package com.acme.finance.spendctl.purchasecard.cardquota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalPurchaseCardQuotaWorkflows {
    private GlobalPurchaseCardQuotaWorkflows() {}

    public static GlobalPurchaseCardQuotaDesk newGlobalPurchaseCardQuotaDesk(GlobalPurchaseCardQuotaStore store, Clock clock) {
        return new GlobalPurchaseCardQuotaDesk(
                store,
                GlobalPurchaseCardQuotaRules.defaultGlobalPurchaseCardQuotaValidator(),
                clock,
                new ArrayList<>());
    }
}
