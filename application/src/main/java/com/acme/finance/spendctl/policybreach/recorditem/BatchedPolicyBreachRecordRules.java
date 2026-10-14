package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class BatchedPolicyBreachRecordRules {
    private BatchedPolicyBreachRecordRules() {}

    public static BatchedPolicyBreachRecordValidator defaultBatchedPolicyBreachRecordValidator() {
        return new BatchedPolicyBreachRecordValidator(
                new ArrayList<>(List.of(
                        new BatchedPolicyBreachRecordCodePrefixRule("Q"),
                        new BatchedPolicyBreachRecordRequiredTitleRule("batched policy breach record needs a value"),
                        new BatchedPolicyBreachRecordNotesLengthRule(1000))));
    }
}
