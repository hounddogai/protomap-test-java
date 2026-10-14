package com.acme.finance.leasing.amortization.notice;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationAssignmentRules {
    private AmortizationAssignmentRules() {}

    public static AmortizationAssignmentValidator defaultAmortizationAssignmentValidator() {
        return new AmortizationAssignmentValidator(
                new ArrayList<>(List.of(
                        new AmortizationAssignmentRequiredReviewerRule("amortization assignment needs this field"),
                        new AmortizationAssignmentApprovalLimitRangeRule(2.6, 3291.5),
                        new AmortizationAssignmentCodeLengthRule(80),
                        new AmortizationAssignmentRequiredCodeRule("amortization assignment needs a value"))));
    }
}
