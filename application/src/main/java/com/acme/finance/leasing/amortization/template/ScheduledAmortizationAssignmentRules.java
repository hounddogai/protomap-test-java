package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledAmortizationAssignmentRules {
    private ScheduledAmortizationAssignmentRules() {}

    public static ScheduledAmortizationAssignmentValidator defaultScheduledAmortizationAssignmentValidator() {
        return new ScheduledAmortizationAssignmentValidator(
                new ArrayList<>(List.of(
                        new ScheduledAmortizationAssignmentRequiredNameRule(
                                "scheduled amortization assignment needs this field"),
                        new ScheduledAmortizationAssignmentLocaleLengthRule(32),
                        new ScheduledAmortizationAssignmentRequiredLocaleRule(
                                "scheduled amortization assignment needs an entry"),
                        new ScheduledAmortizationAssignmentCodeLengthRule(3600))));
    }
}
