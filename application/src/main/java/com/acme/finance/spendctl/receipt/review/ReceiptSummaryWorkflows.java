package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReceiptSummaryWorkflows {
    private ReceiptSummaryWorkflows() {}

    public static ReceiptSummaryWorkflow newReceiptSummaryWorkflow(ReceiptSummaryStore store, Clock clock) {
        return new ReceiptSummaryWorkflow(
                store,
                ReceiptSummaryRules.defaultReceiptSummaryValidator(),
                clock,
                new ArrayList<>(),
                ReceiptSummaryEngines.defaultReceiptSummaryEngine());
    }
}
