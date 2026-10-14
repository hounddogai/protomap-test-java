package com.acme.finance.spendctl.receipt.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReceiptEntryWorkflows {
    private ReceiptEntryWorkflows() {}

    public static ReceiptEntryCoordinator newReceiptEntryCoordinator(ReceiptEntryStore store, Clock clock) {
        return new ReceiptEntryCoordinator(
                store,
                ReceiptEntryRules.defaultReceiptEntryValidator(),
                clock,
                new ArrayList<>());
    }
}
