package com.acme.finance.spendctl.receipt.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientReceiptVarianceWorkflows {
    private LenientReceiptVarianceWorkflows() {}

    public static LenientReceiptVarianceWorkflow newLenientReceiptVarianceWorkflow(LenientReceiptVarianceStore store, Clock clock) {
        return new LenientReceiptVarianceWorkflow(
                store,
                LenientReceiptVarianceRules.defaultLenientReceiptVarianceValidator(),
                clock,
                new ArrayList<>(),
                LenientReceiptVarianceEngines.defaultLenientReceiptVarianceEngine());
    }
}
