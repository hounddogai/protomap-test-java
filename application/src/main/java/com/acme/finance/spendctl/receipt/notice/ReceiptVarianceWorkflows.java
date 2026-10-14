package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReceiptVarianceWorkflows {
    private ReceiptVarianceWorkflows() {}

    public static ReceiptVarianceService newReceiptVarianceService(ReceiptVarianceStore store, Clock clock) {
        return new ReceiptVarianceService(
                store,
                ReceiptVarianceRules.defaultReceiptVarianceValidator(),
                clock,
                new ArrayList<>(),
                ReceiptVarianceEngines.defaultReceiptVarianceEngine());
    }
}
