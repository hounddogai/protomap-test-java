package com.acme.finance.spendctl.receipt.receiptquota;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ReceiptRequestWorkflows {
    private ReceiptRequestWorkflows() {}

    public static ReceiptRequestManager newReceiptRequestManager(ReceiptRequestStore store, Clock clock, Registry flags) {
        return new ReceiptRequestManager(
                store,
                ReceiptRequestRules.defaultReceiptRequestValidator(),
                clock,
                new ArrayList<>(),
                ReceiptRequestEngines.defaultReceiptRequestEngine(flags));
    }
}
