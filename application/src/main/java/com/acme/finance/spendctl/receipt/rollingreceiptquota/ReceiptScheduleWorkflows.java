package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReceiptScheduleWorkflows {
    private ReceiptScheduleWorkflows() {}

    public static ReceiptScheduleWorkflow newReceiptScheduleWorkflow(ReceiptScheduleStore store, Clock clock) {
        return new ReceiptScheduleWorkflow(
                store,
                ReceiptScheduleRules.defaultReceiptScheduleValidator(),
                clock,
                new ArrayList<>());
    }
}
