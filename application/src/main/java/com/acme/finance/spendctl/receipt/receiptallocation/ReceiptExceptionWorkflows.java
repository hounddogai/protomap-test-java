package com.acme.finance.spendctl.receipt.receiptallocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ReceiptExceptionWorkflows {
    private ReceiptExceptionWorkflows() {}

    public static ReceiptExceptionManager newReceiptExceptionManager(ReceiptExceptionStore store, Clock clock, Registry flags) {
        return new ReceiptExceptionManager(
                store,
                ReceiptExceptionRules.defaultReceiptExceptionValidator(),
                clock,
                new ArrayList<>(),
                ReceiptExceptionEngines.defaultReceiptExceptionEngine(flags));
    }
}
