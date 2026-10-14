package com.acme.finance.investor.commitment.target;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalCommitmentAssignmentRules {
    private SeasonalCommitmentAssignmentRules() {}

    public static SeasonalCommitmentAssignmentValidator defaultSeasonalCommitmentAssignmentValidator() {
        return new SeasonalCommitmentAssignmentValidator(
                new ArrayList<>(List.of(
                        new SeasonalCommitmentAssignmentRequiredCodeRule("seasonal commitment assignment needs an entry"),
                        new SeasonalCommitmentAssignmentGlAccountLengthRule(3600),
                        new SeasonalCommitmentAssignmentThresholdRangeRule(1.2, 1099.5),
                        new SeasonalCommitmentAssignmentCodeLengthRule(32))));
    }
}
