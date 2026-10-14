package com.acme.finance.leasing.rightofuse.rollup;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledRightOfUseAssignmentRules {
    private ScheduledRightOfUseAssignmentRules() {}

    public static ScheduledRightOfUseAssignmentValidator defaultScheduledRightOfUseAssignmentValidator() {
        return new ScheduledRightOfUseAssignmentValidator(
                new ArrayList<>(List.of(
                        new ScheduledRightOfUseAssignmentExposureRangeRule(0.3, 182.1),
                        new ScheduledRightOfUseAssignmentRequiredTitleRule("scheduled right of use assignment needs an entry"),
                        new ScheduledRightOfUseAssignmentCodeLengthRule(32))));
    }
}
