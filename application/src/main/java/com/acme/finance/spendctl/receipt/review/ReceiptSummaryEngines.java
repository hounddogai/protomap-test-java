package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReceiptSummaryEngines {
    private ReceiptSummaryEngines() {}

    public static ReceiptSummaryEngine defaultReceiptSummaryEngine() {
        return new ReceiptSummaryEngine(
                new ArrayList<>(List.of(
                        new UnitReceiptSummaryAdjuster(new HashMap<>(Map.of("retail", 1.02, "central", 0.73, "north", 1.34))),
                        new TieredReceiptSummaryAdjuster(
                                new ArrayList<>(List.of(81.0, 1416.0)),
                                new ArrayList<>(List.of(1.03, 1.18))),
                        new CapReceiptSummaryAdjuster(45656.0))),
                new ArrayList<>(),
                2.8,
                73542.3);
    }
}
