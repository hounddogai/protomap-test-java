package com.acme.finance.spendctl.purchasecard.quota;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardQuotaEngines {
    private PurchaseCardQuotaEngines() {}

    public static PurchaseCardQuotaEngine defaultPurchaseCardQuotaEngine() {
        return new PurchaseCardQuotaEngine(
                new ArrayList<>(List.of(
                        new TieredPurchaseCardQuotaAdjuster(
                                new ArrayList<>(List.of(5690.0, 8480.0, 8652.0)),
                                new ArrayList<>(List.of(0.95, 0.89, 1.08))),
                        new PercentPurchaseCardQuotaAdjuster(17.1),
                        new RoundingPurchaseCardQuotaAdjuster(0.5))),
                new ArrayList<>(),
                0.7,
                39835.1);
    }
}
