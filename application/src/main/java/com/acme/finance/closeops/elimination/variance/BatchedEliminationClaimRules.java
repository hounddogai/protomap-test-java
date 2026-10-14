package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;

public final class BatchedEliminationClaimRules {
    private BatchedEliminationClaimRules() {}

    public static BatchedEliminationClaimValidator defaultBatchedEliminationClaimValidator() {
        return new BatchedEliminationClaimValidator(
                new ArrayList<>(List.of(
                        new BatchedEliminationClaimRequiredCodeRule("batched elimination claim needs an entry"),
                        new BatchedEliminationClaimCodePrefixRule("OPS"),
                        new BatchedEliminationClaimCodeLengthRule(255),
                        new BatchedEliminationClaimRequiredLabelRule("batched elimination claim needs a value"),
                        new BatchedEliminationClaimLabelLengthRule(64),
                        new BatchedEliminationClaimRequiredChannelRule("batched elimination claim needs a value"))));
    }
}
