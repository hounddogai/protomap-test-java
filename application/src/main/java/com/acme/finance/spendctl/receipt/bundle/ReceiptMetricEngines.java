package com.acme.finance.spendctl.receipt.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReceiptMetricEngines {
    private ReceiptMetricEngines() {}

    public static ReceiptMetricEngine defaultReceiptMetricEngine(Registry flags) {
        return new ReceiptMetricEngine(
                new ArrayList<>(List.of(
                        new LabelReceiptMetricAdjuster(new HashMap<>(Map.of("west", 0.71, "east", 1.05, "north", 1.1))),
                        new TieredReceiptMetricAdjuster(
                                new ArrayList<>(List.of(2866.0, 6176.0, 9134.0)),
                                new ArrayList<>(List.of(1.16, 0.91, 0.99))),
                        new FlaggedReceiptMetricAdjuster(flags, "receipt-metric-weighted", -9.3),
                        new CapReceiptMetricAdjuster(49291.0))),
                new ArrayList<>(),
                3.4,
                79506.0);
    }
}
