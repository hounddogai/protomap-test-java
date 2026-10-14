package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReceiptCycleWorkflows {
    private ReceiptCycleWorkflows() {}

    public static ReceiptCycleCoordinator newReceiptCycleCoordinator(ReceiptCycleStore store, Clock clock) {
        return new ReceiptCycleCoordinator(
                store,
                ReceiptCycleRules.defaultReceiptCycleValidator(),
                clock,
                new ArrayList<>());
    }
}
