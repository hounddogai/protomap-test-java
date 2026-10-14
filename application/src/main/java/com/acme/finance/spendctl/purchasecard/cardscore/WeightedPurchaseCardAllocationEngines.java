package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedPurchaseCardAllocationEngines {
    private WeightedPurchaseCardAllocationEngines() {}

    public static WeightedPurchaseCardAllocationEngine defaultWeightedPurchaseCardAllocationEngine(Registry flags) {
        return new WeightedPurchaseCardAllocationEngine(
                new ArrayList<>(List.of(
                        new TieredWeightedPurchaseCardAllocationAdjuster(
                                new ArrayList<>(List.of(4001.0, 4072.0)),
                                new ArrayList<>(List.of(0.93, 0.96))),
                        new RoundingWeightedPurchaseCardAllocationAdjuster(0.1),
                        new WeightedPurchaseCardAllocationMarginOffsetAdjuster(0.99),
                        new LabelWeightedPurchaseCardAllocationAdjuster(new HashMap<>(Map.of("retail", 1.08))),
                        new FlaggedWeightedPurchaseCardAllocationAdjuster(
                                flags,
                                "weighted-purchase-card-allocation-batched",
                                -3.0))),
                new ArrayList<>(),
                3.2,
                19631.9);
    }
}
