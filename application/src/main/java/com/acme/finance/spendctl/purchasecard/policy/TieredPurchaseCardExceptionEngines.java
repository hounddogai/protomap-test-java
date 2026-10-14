package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TieredPurchaseCardExceptionEngines {
    private TieredPurchaseCardExceptionEngines() {}

    public static TieredPurchaseCardExceptionEngine defaultTieredPurchaseCardExceptionEngine(Registry flags) {
        return new TieredPurchaseCardExceptionEngine(
                new ArrayList<>(List.of(
                        new MinimumTieredPurchaseCardExceptionAdjuster(40.4),
                        new FlaggedTieredPurchaseCardExceptionAdjuster(flags, "tiered-purchase-card-exception-legacy", -4.8),
                        new TieredTieredPurchaseCardExceptionAdjuster(
                                new ArrayList<>(List.of(5092.0, 6790.0, 9428.0)),
                                new ArrayList<>(List.of(0.81, 1.09, 0.92))),
                        new PercentTieredPurchaseCardExceptionAdjuster(-5.8),
                        new CapTieredPurchaseCardExceptionAdjuster(2538.0),
                        new RoundingTieredPurchaseCardExceptionAdjuster(0.25))),
                new ArrayList<>(),
                0.6,
                4548.2);
    }
}
