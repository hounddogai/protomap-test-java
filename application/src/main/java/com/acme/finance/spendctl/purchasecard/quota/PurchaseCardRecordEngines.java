package com.acme.finance.spendctl.purchasecard.quota;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardRecordEngines {
    private PurchaseCardRecordEngines() {}

    public static PurchaseCardRecordEngine defaultPurchaseCardRecordEngine() {
        return new PurchaseCardRecordEngine(
                new ArrayList<>(List.of(
                        new PercentPurchaseCardRecordAdjuster(15.9),
                        new TieredPurchaseCardRecordAdjuster(
                                new ArrayList<>(List.of(4906.0, 5666.0, 9385.0)),
                                new ArrayList<>(List.of(1.15, 0.89, 0.97))),
                        new MinimumPurchaseCardRecordAdjuster(18.4),
                        new PurchaseCardRecordMaximumOffsetAdjuster(0.56))),
                new ArrayList<>(),
                0.3,
                40263.7);
    }
}
