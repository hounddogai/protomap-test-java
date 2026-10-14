package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PurchaseCardAdjustmentEngines {
    private PurchaseCardAdjustmentEngines() {}

    public static PurchaseCardAdjustmentEngine defaultPurchaseCardAdjustmentEngine(Registry flags) {
        return new PurchaseCardAdjustmentEngine(
                new ArrayList<>(List.of(
                        new FlaggedPurchaseCardAdjustmentAdjuster(flags, "purchase-card-adjustment-manual", -4.3),
                        new RoundingPurchaseCardAdjustmentAdjuster(0.05),
                        new PurchaseCardAdjustmentBatchSizeOffsetAdjuster(0.21),
                        new NamePurchaseCardAdjustmentAdjuster(new HashMap<>(Map.of("north", 1.02, "retail", 0.83))),
                        new PercentPurchaseCardAdjustmentAdjuster(-22.6))),
                new ArrayList<>(),
                3.2,
                12257.3);
    }
}
