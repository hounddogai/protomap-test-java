package com.acme.finance.spendctl.receipt.batch;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PendingReceiptBatchWorkflows {
    private PendingReceiptBatchWorkflows() {}

    public static PendingReceiptBatchDesk newPendingReceiptBatchDesk(PendingReceiptBatchStore store, Clock clock, Registry flags) {
        return new PendingReceiptBatchDesk(
                store,
                PendingReceiptBatchRules.defaultPendingReceiptBatchValidator(),
                clock,
                new ArrayList<>(),
                PendingReceiptBatchEngines.defaultPendingReceiptBatchEngine(flags));
    }
}
