package com.acme.finance.spendctl.purchasecard.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class WeightedPurchaseCardRecordEngines {
    private WeightedPurchaseCardRecordEngines() {}

    public static WeightedPurchaseCardRecordEngine defaultWeightedPurchaseCardRecordEngine(Registry flags) {
        return new WeightedPurchaseCardRecordEngine(
                new ArrayList<>(List.of(
                        new TieredWeightedPurchaseCardRecordAdjuster(
                                new ArrayList<>(List.of(8190.0, 8534.0)),
                                new ArrayList<>(List.of(1.01, 0.95))),
                        new RoundingWeightedPurchaseCardRecordAdjuster(5.0),
                        new FlaggedWeightedPurchaseCardRecordAdjuster(flags, "weighted-purchase-card-record-regional", -5.8),
                        new WeightedPurchaseCardRecordPriorityOffsetAdjuster(0.39),
                        new PercentWeightedPurchaseCardRecordAdjuster(6.9))),
                new ArrayList<>(),
                2.0,
                31468.1);
    }
}
