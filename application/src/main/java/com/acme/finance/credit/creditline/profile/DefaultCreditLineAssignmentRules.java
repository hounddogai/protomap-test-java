package com.acme.finance.credit.creditline.profile;

import java.util.ArrayList;
import java.util.List;

public final class DefaultCreditLineAssignmentRules {
    private DefaultCreditLineAssignmentRules() {}

    public static DefaultCreditLineAssignmentValidator defaultDefaultCreditLineAssignmentValidator() {
        return new DefaultCreditLineAssignmentValidator(
                new ArrayList<>(List.of(
                        new DefaultCreditLineAssignmentLabelLengthRule(80),
                        new DefaultCreditLineAssignmentRequiredChecksumRule("default credit line assignment needs a value"),
                        new DefaultCreditLineAssignmentWindowDaysRangeRule(3600, 3600),
                        new DefaultCreditLineAssignmentRequiredRegionRule("default credit line assignment needs this field"),
                        new DefaultCreditLineAssignmentBatchSizeRangeRule(80, 120))));
    }
}
