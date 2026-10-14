package com.acme.finance.investor.commitment.milestone;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentMappingRules {
    private CommitmentMappingRules() {}

    public static CommitmentMappingValidator defaultCommitmentMappingValidator() {
        return new CommitmentMappingValidator(
                new ArrayList<>(List.of(
                        new CommitmentMappingRequiredSourceRule("commitment mapping needs an entry"),
                        new CommitmentMappingSourceLengthRule(86400),
                        new CommitmentMappingTagsLimitRule(1000, new ArrayList<>(List.of("pending", "default", "lenient"))),
                        new CommitmentMappingRequiredDescriptionRule("commitment mapping needs an entry"),
                        new CommitmentMappingAllowedTimezoneRule(new ArrayList<>(List.of("regional", "adaptive", "scheduled"))))));
    }
}
