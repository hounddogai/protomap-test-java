package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryReceiptReviewWorkflows {
    private PrimaryReceiptReviewWorkflows() {}

    public static PrimaryReceiptReviewManager newPrimaryReceiptReviewManager(PrimaryReceiptReviewStore store, Clock clock) {
        return new PrimaryReceiptReviewManager(
                store,
                PrimaryReceiptReviewRules.defaultPrimaryReceiptReviewValidator(),
                clock,
                new ArrayList<>(),
                PrimaryReceiptReviewEngines.defaultPrimaryReceiptReviewEngine());
    }
}
