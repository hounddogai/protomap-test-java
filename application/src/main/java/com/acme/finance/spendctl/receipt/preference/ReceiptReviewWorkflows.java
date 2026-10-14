package com.acme.finance.spendctl.receipt.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReceiptReviewWorkflows {
    private ReceiptReviewWorkflows() {}

    public static ReceiptReviewCoordinator newReceiptReviewCoordinator(ReceiptReviewStore store, Clock clock) {
        return new ReceiptReviewCoordinator(
                store,
                ReceiptReviewRules.defaultReceiptReviewValidator(),
                clock,
                new ArrayList<>(),
                ReceiptReviewEngines.defaultReceiptReviewEngine());
    }
}
