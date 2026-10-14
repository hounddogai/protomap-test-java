package com.acme.finance.closeops.elimination.draft;

import java.util.ArrayList;
import java.util.List;

public final class BatchedEliminationVarianceRules {
    private BatchedEliminationVarianceRules() {}

    public static BatchedEliminationVarianceValidator defaultBatchedEliminationVarianceValidator() {
        return new BatchedEliminationVarianceValidator(
                new ArrayList<>(List.of(
                        new BatchedEliminationVarianceApprovalLimitRangeRule(6.1, 3760.2),
                        new BatchedEliminationVarianceRequiredCodeRule("batched elimination variance needs an entry"),
                        new BatchedEliminationVarianceAllowedNameRule(new ArrayList<>(List.of("strict"))))));
    }
}
