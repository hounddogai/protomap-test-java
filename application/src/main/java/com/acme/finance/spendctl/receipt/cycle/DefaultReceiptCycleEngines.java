package com.acme.finance.spendctl.receipt.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultReceiptCycleEngines {
    private DefaultReceiptCycleEngines() {}

    public static DefaultReceiptCycleEngine defaultDefaultReceiptCycleEngine() {
        return new DefaultReceiptCycleEngine(
                new ArrayList<>(List.of(
                        new RoundingDefaultReceiptCycleAdjuster(0.25),
                        new TieredDefaultReceiptCycleAdjuster(
                                new ArrayList<>(List.of(1343.0, 4145.0, 8013.0)),
                                new ArrayList<>(List.of(1.18, 0.99, 0.98))),
                        new LabelDefaultReceiptCycleAdjuster(new HashMap<>(Map.of("north", 0.89))),
                        new CapDefaultReceiptCycleAdjuster(25278.0),
                        new DefaultReceiptCycleFloorValueOffsetAdjuster(0.61))),
                new ArrayList<>(),
                1.6,
                86541.5);
    }
}
