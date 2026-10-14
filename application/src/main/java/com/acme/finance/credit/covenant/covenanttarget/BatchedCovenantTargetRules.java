package com.acme.finance.credit.covenant.covenanttarget;

import java.util.ArrayList;
import java.util.List;

public final class BatchedCovenantTargetRules {
    private BatchedCovenantTargetRules() {}

    public static BatchedCovenantTargetValidator defaultBatchedCovenantTargetValidator() {
        return new BatchedCovenantTargetValidator(
                new ArrayList<>(List.of(
                        new BatchedCovenantTargetCodeLengthRule(1000),
                        new BatchedCovenantTargetCodePrefixRule("REF"),
                        new BatchedCovenantTargetRequiredLabelRule("batched covenant target needs this field"),
                        new BatchedCovenantTargetRequiredCodeRule("batched covenant target needs a value"),
                        new BatchedCovenantTargetTagsLimitRule(32, new ArrayList<>()))));
    }
}
