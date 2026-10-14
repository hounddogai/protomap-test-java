package com.acme.finance.spendctl.purchasecard.cardmilestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RegionalPurchaseCardAdjustmentEngines {
    private RegionalPurchaseCardAdjustmentEngines() {}

    public static RegionalPurchaseCardAdjustmentEngine defaultRegionalPurchaseCardAdjustmentEngine(Registry flags) {
        return new RegionalPurchaseCardAdjustmentEngine(
                new ArrayList<>(List.of(
                        new PercentRegionalPurchaseCardAdjustmentAdjuster(-16.4),
                        new FlaggedRegionalPurchaseCardAdjustmentAdjuster(
                                flags,
                                "regional-purchase-card-adjustment-global",
                                1.0),
                        new CapRegionalPurchaseCardAdjustmentAdjuster(11835.0))),
                new ArrayList<>(),
                1.6,
                50498.3);
    }
}
