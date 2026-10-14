package com.acme.finance.spendctl.purchasecard.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PurchaseCardExceptionEngines {
    private PurchaseCardExceptionEngines() {}

    public static PurchaseCardExceptionEngine defaultPurchaseCardExceptionEngine(Registry flags) {
        return new PurchaseCardExceptionEngine(
                new ArrayList<>(List.of(
                        new FlaggedPurchaseCardExceptionAdjuster(flags, "purchase-card-exception-batched", 5.4),
                        new NamePurchaseCardExceptionAdjuster(
                                new HashMap<>(Map.of("north", 1.15, "retail", 0.73, "online", 0.98))),
                        new MinimumPurchaseCardExceptionAdjuster(36.3))),
                new ArrayList<>(),
                0.6,
                87277.5);
    }
}
