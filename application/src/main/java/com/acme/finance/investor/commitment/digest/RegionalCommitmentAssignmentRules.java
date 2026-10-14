package com.acme.finance.investor.commitment.digest;

import java.util.ArrayList;
import java.util.List;

public final class RegionalCommitmentAssignmentRules {
    private RegionalCommitmentAssignmentRules() {}

    public static RegionalCommitmentAssignmentValidator defaultRegionalCommitmentAssignmentValidator() {
        return new RegionalCommitmentAssignmentValidator(
                new ArrayList<>(List.of(
                        new RegionalCommitmentAssignmentCounterpartyLengthRule(86400),
                        new RegionalCommitmentAssignmentLabelLengthRule(255),
                        new RegionalCommitmentAssignmentCodeLengthRule(120))));
    }
}
