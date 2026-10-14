package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ReceiptTierWorkflows {
    private ReceiptTierWorkflows() {}

    public static ReceiptTierWorkflow newReceiptTierWorkflow(ReceiptTierStore store, Clock clock, Registry flags) {
        return new ReceiptTierWorkflow(
                store,
                ReceiptTierRules.defaultReceiptTierValidator(),
                clock,
                new ArrayList<>(),
                ReceiptTierEngines.defaultReceiptTierEngine(flags));
    }
}
