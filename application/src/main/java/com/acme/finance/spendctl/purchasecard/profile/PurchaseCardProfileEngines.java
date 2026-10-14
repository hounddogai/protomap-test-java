package com.acme.finance.spendctl.purchasecard.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PurchaseCardProfileEngines {
    private PurchaseCardProfileEngines() {}

    public static PurchaseCardProfileEngine defaultPurchaseCardProfileEngine() {
        return new PurchaseCardProfileEngine(
                new ArrayList<>(List.of(
                        new LabelPurchaseCardProfileAdjuster(new HashMap<>(Map.of("west", 1.32))),
                        new PercentPurchaseCardProfileAdjuster(20.6),
                        new PurchaseCardProfileBatchSizeOffsetAdjuster(0.75))),
                new ArrayList<>(),
                1.0,
                2426.3);
    }
}
