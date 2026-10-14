package com.acme.finance.spendctl.receipt.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReceiptVarianceEngines {
    private ReceiptVarianceEngines() {}

    public static ReceiptVarianceEngine defaultReceiptVarianceEngine() {
        return new ReceiptVarianceEngine(
                new ArrayList<>(List.of(
                        new ReceiptVarianceCapacityOffsetAdjuster(0.61),
                        new LabelReceiptVarianceAdjuster(new HashMap<>(Map.of("south", 0.99))),
                        new MinimumReceiptVarianceAdjuster(5.4),
                        new RoundingReceiptVarianceAdjuster(0.25),
                        new PercentReceiptVarianceAdjuster(-19.4))),
                new ArrayList<>(),
                3.8,
                12808.0);
    }
}
