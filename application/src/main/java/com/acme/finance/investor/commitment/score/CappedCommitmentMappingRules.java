package com.acme.finance.investor.commitment.score;

import java.util.ArrayList;
import java.util.List;

public final class CappedCommitmentMappingRules {
    private CappedCommitmentMappingRules() {}

    public static CappedCommitmentMappingValidator defaultCappedCommitmentMappingValidator() {
        return new CappedCommitmentMappingValidator(
                new ArrayList<>(List.of(
                        new CappedCommitmentMappingCodePrefixRule("REF"),
                        new CappedCommitmentMappingInterestRateRangeRule(3.8, 3778.3),
                        new CappedCommitmentMappingNameLengthRule(86400),
                        new CappedCommitmentMappingFloorValueRangeRule(1.2, 1083.3),
                        new CappedCommitmentMappingFxRateRangeRule(1.2, 4654.5),
                        new CappedCommitmentMappingCodeLengthRule(64))));
    }
}
