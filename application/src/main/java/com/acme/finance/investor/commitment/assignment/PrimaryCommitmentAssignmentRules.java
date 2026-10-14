package com.acme.finance.investor.commitment.assignment;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryCommitmentAssignmentRules {
    private PrimaryCommitmentAssignmentRules() {}

    public static PrimaryCommitmentAssignmentValidator defaultPrimaryCommitmentAssignmentValidator() {
        return new PrimaryCommitmentAssignmentValidator(
                new ArrayList<>(List.of(
                        new PrimaryCommitmentAssignmentCodeLengthRule(3600),
                        new PrimaryCommitmentAssignmentActiveGuardRule(1000),
                        new PrimaryCommitmentAssignmentLabelLengthRule(16),
                        new PrimaryCommitmentAssignmentCodePrefixRule("OPS"),
                        new PrimaryCommitmentAssignmentRequiredCounterpartyRule("primary commitment assignment needs a value"),
                        new PrimaryCommitmentAssignmentApprovalLimitRangeRule(5.5, 2147.2))));
    }
}
