package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PurchaseCardForecastWorkflows {
    private PurchaseCardForecastWorkflows() {}

    public static PurchaseCardForecastDesk newPurchaseCardForecastDesk(PurchaseCardForecastStore store, Clock clock, Registry flags) {
        return new PurchaseCardForecastDesk(
                store,
                PurchaseCardForecastRules.defaultPurchaseCardForecastValidator(),
                clock,
                new ArrayList<>(),
                PurchaseCardForecastEngines.defaultPurchaseCardForecastEngine(flags));
    }
}
