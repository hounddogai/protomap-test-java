package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryReceiptReviewEngines {
    private PrimaryReceiptReviewEngines() {}

    public static PrimaryReceiptReviewEngine defaultPrimaryReceiptReviewEngine() {
        return new PrimaryReceiptReviewEngine(
                new ArrayList<>(List.of(
                        new RoundingPrimaryReceiptReviewAdjuster(1.0),
                        new LabelPrimaryReceiptReviewAdjuster(new HashMap<>(Map.of("east", 0.71))),
                        new PrimaryReceiptReviewCreatedAtOffsetAdjuster(0.12))),
                new ArrayList<>(),
                4.9,
                75384.1);
    }
}
