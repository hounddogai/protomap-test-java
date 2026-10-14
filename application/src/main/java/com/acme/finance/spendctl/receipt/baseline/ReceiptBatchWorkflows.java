package com.acme.finance.spendctl.receipt.baseline;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ReceiptBatchWorkflows {
    private ReceiptBatchWorkflows() {}

    public static ReceiptBatchWorkflow newReceiptBatchWorkflow(ReceiptBatchStore store, Clock clock, Registry flags) {
        return new ReceiptBatchWorkflow(
                store,
                ReceiptBatchRules.defaultReceiptBatchValidator(),
                clock,
                new ArrayList<>(),
                ReceiptBatchEngines.defaultReceiptBatchEngine(flags));
    }
}
