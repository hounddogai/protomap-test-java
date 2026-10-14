package com.acme.finance.investor.allocation.allocationwindow;

import java.util.ArrayList;
import java.util.List;

public final class BatchedAllocationAgreementRules {
    private BatchedAllocationAgreementRules() {}

    public static BatchedAllocationAgreementValidator defaultBatchedAllocationAgreementValidator() {
        return new BatchedAllocationAgreementValidator(
                new ArrayList<>(List.of(
                        new BatchedAllocationAgreementDurationMinutesRangeRule(16, 3600),
                        new BatchedAllocationAgreementRequiredSegmentRule("batched allocation agreement needs a value"),
                        new BatchedAllocationAgreementAllowedSegmentRule(new ArrayList<>(List.of("scheduled"))),
                        new BatchedAllocationAgreementLabelLengthRule(255),
                        new BatchedAllocationAgreementCapacityRangeRule(64, 3600),
                        new BatchedAllocationAgreementCodePrefixRule("REF"))));
    }
}
