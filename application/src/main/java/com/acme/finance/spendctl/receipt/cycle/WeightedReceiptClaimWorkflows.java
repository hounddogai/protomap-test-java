package com.acme.finance.spendctl.receipt.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedReceiptClaimWorkflows {
    private WeightedReceiptClaimWorkflows() {}

    public static WeightedReceiptClaimWorkflow newWeightedReceiptClaimWorkflow(WeightedReceiptClaimStore store, Clock clock) {
        return new WeightedReceiptClaimWorkflow(
                store,
                WeightedReceiptClaimRules.defaultWeightedReceiptClaimValidator(),
                clock,
                new ArrayList<>());
    }
}
