package com.acme.finance.spendctl.receipt.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReceiptPlanWorkflows {
    private ReceiptPlanWorkflows() {}

    public static ReceiptPlanManager newReceiptPlanManager(ReceiptPlanStore store, Clock clock) {
        return new ReceiptPlanManager(store, ReceiptPlanRules.defaultReceiptPlanValidator(), clock, new ArrayList<>());
    }
}
