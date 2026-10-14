package com.acme.finance.spendctl.receipt.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ReceiptScoreEngines {
    private ReceiptScoreEngines() {}

    public static ReceiptScoreEngine defaultReceiptScoreEngine(Registry flags) {
        return new ReceiptScoreEngine(
                new ArrayList<>(List.of(
                        new PercentReceiptScoreAdjuster(11.7),
                        new ReceiptScoreWindowDaysOffsetAdjuster(1.75),
                        new MinimumReceiptScoreAdjuster(46.4),
                        new FlaggedReceiptScoreAdjuster(flags, "receipt-score-rolling", 4.4),
                        new CapReceiptScoreAdjuster(44826.0))),
                new ArrayList<>(),
                4.4,
                90692.8);
    }
}
