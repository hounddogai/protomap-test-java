package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ReceiptProfileWorkflows {
    private ReceiptProfileWorkflows() {}

    public static ReceiptProfileCoordinator newReceiptProfileCoordinator(ReceiptProfileStore store, Clock clock, Registry flags) {
        return new ReceiptProfileCoordinator(
                store,
                ReceiptProfileRules.defaultReceiptProfileValidator(),
                clock,
                new ArrayList<>(),
                ReceiptProfileEngines.defaultReceiptProfileEngine(flags));
    }
}
