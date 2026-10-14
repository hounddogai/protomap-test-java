package com.acme.finance.leasing.rightofuse.assignment;

import java.util.ArrayList;
import java.util.List;

public final class LegacyRightOfUseAssignmentRules {
    private LegacyRightOfUseAssignmentRules() {}

    public static LegacyRightOfUseAssignmentValidator defaultLegacyRightOfUseAssignmentValidator() {
        return new LegacyRightOfUseAssignmentValidator(
                new ArrayList<>(List.of(
                        new LegacyRightOfUseAssignmentCodeLengthRule(255),
                        new LegacyRightOfUseAssignmentFxRateRangeRule(0.4, 4072.5),
                        new LegacyRightOfUseAssignmentRequiredCodeRule("legacy right of use assignment needs a value"),
                        new LegacyRightOfUseAssignmentAllowedCodeRule(new ArrayList<>(List.of("lenient", "regional"))))));
    }
}
