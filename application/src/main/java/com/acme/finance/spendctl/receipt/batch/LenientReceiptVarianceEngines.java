package com.acme.finance.spendctl.receipt.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientReceiptVarianceEngines {
    private LenientReceiptVarianceEngines() {}

    public static LenientReceiptVarianceEngine defaultLenientReceiptVarianceEngine() {
        return new LenientReceiptVarianceEngine(
                new ArrayList<>(List.of(
                        new SegmentLenientReceiptVarianceAdjuster(new HashMap<>(Map.of("east", 0.93, "south", 1.2))),
                        new MinimumLenientReceiptVarianceAdjuster(8.5),
                        new TieredLenientReceiptVarianceAdjuster(
                                new ArrayList<>(List.of(383.0, 1050.0, 6397.0, 9220.0)),
                                new ArrayList<>(List.of(0.97, 0.99, 1.05, 0.88))),
                        new PercentLenientReceiptVarianceAdjuster(17.3),
                        new RoundingLenientReceiptVarianceAdjuster(0.05))),
                new ArrayList<>(),
                1.8,
                80317.1);
    }
}
