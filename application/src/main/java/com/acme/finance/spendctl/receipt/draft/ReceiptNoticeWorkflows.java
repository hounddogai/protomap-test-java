package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReceiptNoticeWorkflows {
    private ReceiptNoticeWorkflows() {}

    public static ReceiptNoticeWorkflow newReceiptNoticeWorkflow(ReceiptNoticeStore store, Clock clock) {
        return new ReceiptNoticeWorkflow(
                store,
                ReceiptNoticeRules.defaultReceiptNoticeValidator(),
                clock,
                new ArrayList<>());
    }
}
