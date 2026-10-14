package com.acme.finance.spendctl.receipt.preference;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptReviewEngines {
    private ReceiptReviewEngines() {}

    public static ReceiptReviewEngine defaultReceiptReviewEngine() {
        return new ReceiptReviewEngine(
                new ArrayList<>(List.of(
                        new RoundingReceiptReviewAdjuster(0.1),
                        new MinimumReceiptReviewAdjuster(34.1),
                        new CapReceiptReviewAdjuster(18765.0))),
                new ArrayList<>(),
                1.6,
                93690.3);
    }
}
