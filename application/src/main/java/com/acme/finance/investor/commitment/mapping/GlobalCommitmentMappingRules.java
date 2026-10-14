package com.acme.finance.investor.commitment.mapping;

import java.util.ArrayList;
import java.util.List;

public final class GlobalCommitmentMappingRules {
    private GlobalCommitmentMappingRules() {}

    public static GlobalCommitmentMappingValidator defaultGlobalCommitmentMappingValidator() {
        return new GlobalCommitmentMappingValidator(
                new ArrayList<>(List.of(
                        new GlobalCommitmentMappingTitleLengthRule(255),
                        new GlobalCommitmentMappingRequiredRegionRule("global commitment mapping needs this field"),
                        new GlobalCommitmentMappingRequiredTitleRule("global commitment mapping needs an entry"),
                        new GlobalCommitmentMappingRegionLengthRule(86400),
                        new GlobalCommitmentMappingCodeLengthRule(32))));
    }
}
