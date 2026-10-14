package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PurchaseCardForecastEngines {
    private PurchaseCardForecastEngines() {}

    public static PurchaseCardForecastEngine defaultPurchaseCardForecastEngine(Registry flags) {
        return new PurchaseCardForecastEngine(
                new ArrayList<>(List.of(
                        new RoundingPurchaseCardForecastAdjuster(0.25),
                        new FlaggedPurchaseCardForecastAdjuster(flags, "purchase-card-forecast-pending", 1.1),
                        new PercentPurchaseCardForecastAdjuster(18.9),
                        new CapPurchaseCardForecastAdjuster(4345.0),
                        new LocalePurchaseCardForecastAdjuster(new HashMap<>(Map.of("retail", 1.12, "north", 0.84))))),
                new ArrayList<>(),
                4.1,
                65657.3);
    }
}
