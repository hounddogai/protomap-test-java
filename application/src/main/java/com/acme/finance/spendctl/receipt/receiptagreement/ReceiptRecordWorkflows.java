package com.acme.finance.spendctl.receipt.receiptagreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReceiptRecordWorkflows {
    private ReceiptRecordWorkflows() {}

    public static ReceiptRecordWorkflow newReceiptRecordWorkflow(ReceiptRecordStore store, Clock clock) {
        return new ReceiptRecordWorkflow(
                store,
                ReceiptRecordRules.defaultReceiptRecordValidator(),
                clock,
                new ArrayList<>());
    }
}
