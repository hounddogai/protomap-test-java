package com.acme.finance.spendctl.receipt.receiptscore;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryReceiptScoreEngines {
    private PrimaryReceiptScoreEngines() {}

    public static PrimaryReceiptScoreEngine defaultPrimaryReceiptScoreEngine(Registry flags) {
        return new PrimaryReceiptScoreEngine(
                new ArrayList<>(List.of(
                        new FlaggedPrimaryReceiptScoreAdjuster(flags, "primary-receipt-score-adaptive", -2.1),
                        new LabelPrimaryReceiptScoreAdjuster(new HashMap<>(Map.of("online", 0.78))),
                        new TieredPrimaryReceiptScoreAdjuster(
                                new ArrayList<>(List.of(3335.0, 4490.0, 6655.0, 6777.0)),
                                new ArrayList<>(List.of(0.92, 1.02, 1.14, 1.04))),
                        new MinimumPrimaryReceiptScoreAdjuster(25.7),
                        new CapPrimaryReceiptScoreAdjuster(1554.0),
                        new PrimaryReceiptScoreSequenceOffsetAdjuster(1.22))),
                new ArrayList<>(),
                4.2,
                57079.9);
    }
}
