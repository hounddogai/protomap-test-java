package com.acme.finance.spendctl.receipt.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ReceiptCheckpointWorkflows {
    private ReceiptCheckpointWorkflows() {}

    public static ReceiptCheckpointManager newReceiptCheckpointManager(ReceiptCheckpointStore store, Clock clock, Registry flags) {
        return new ReceiptCheckpointManager(
                store,
                ReceiptCheckpointRules.defaultReceiptCheckpointValidator(),
                clock,
                new ArrayList<>(),
                ReceiptCheckpointEngines.defaultReceiptCheckpointEngine(flags));
    }
}
