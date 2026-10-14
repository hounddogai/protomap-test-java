package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryAccrualAssignmentRules {
    private PrimaryAccrualAssignmentRules() {}

    public static PrimaryAccrualAssignmentValidator defaultPrimaryAccrualAssignmentValidator() {
        return new PrimaryAccrualAssignmentValidator(
                new ArrayList<>(List.of(
                        new PrimaryAccrualAssignmentVisibleGuardRule(32),
                        new PrimaryAccrualAssignmentCodePrefixRule("ACM"),
                        new PrimaryAccrualAssignmentCodeLengthRule(255))));
    }
}
