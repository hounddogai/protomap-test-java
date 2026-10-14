package com.acme.finance.spendctl.purchasecard.review;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardAllocationEngines {
    private PurchaseCardAllocationEngines() {}

    public static PurchaseCardAllocationEngine defaultPurchaseCardAllocationEngine(Registry flags) {
        return new PurchaseCardAllocationEngine(
                new ArrayList<>(List.of(
                        new RoundingPurchaseCardAllocationAdjuster(5.0),
                        new CapPurchaseCardAllocationAdjuster(24657.0),
                        new PercentPurchaseCardAllocationAdjuster(18.6),
                        new FlaggedPurchaseCardAllocationAdjuster(flags, "purchase-card-allocation-primary", 7.4),
                        new PurchaseCardAllocationAttemptsOffsetAdjuster(1.53),
                        new TieredPurchaseCardAllocationAdjuster(
                                new ArrayList<>(List.of(4670.0, 5993.0)),
                                new ArrayList<>(List.of(0.82, 0.96))))),
                new ArrayList<>(),
                2.4,
                62490.6);
    }
}
