package com.acme.finance.fpna.driver.milestone;

import java.util.ArrayList;
import java.util.List;

public final class BatchedDriverProposalRules {
    private BatchedDriverProposalRules() {}

    public static BatchedDriverProposalValidator defaultBatchedDriverProposalValidator() {
        return new BatchedDriverProposalValidator(
                new ArrayList<>(List.of(
                        new BatchedDriverProposalCodePrefixRule("Q"),
                        new BatchedDriverProposalRequiredContactEmailRule("batched driver proposal needs this field"),
                        new BatchedDriverProposalReviewerLengthRule(32),
                        new BatchedDriverProposalRequiredCodeRule("batched driver proposal needs this field"),
                        new BatchedDriverProposalFloorValueRangeRule(3.1, 4975.7))));
    }
}
