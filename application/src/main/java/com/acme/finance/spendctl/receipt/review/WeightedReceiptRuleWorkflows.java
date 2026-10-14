package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedReceiptRuleWorkflows {
    private WeightedReceiptRuleWorkflows() {}

    public static WeightedReceiptRuleWorkflow newWeightedReceiptRuleWorkflow(WeightedReceiptRuleStore store, Clock clock) {
        return new WeightedReceiptRuleWorkflow(
                store,
                WeightedReceiptRuleRules.defaultWeightedReceiptRuleValidator(),
                clock,
                new ArrayList<>());
    }
}
