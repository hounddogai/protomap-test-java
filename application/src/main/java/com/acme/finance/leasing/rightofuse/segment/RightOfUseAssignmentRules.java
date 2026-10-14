package com.acme.finance.leasing.rightofuse.segment;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseAssignmentRules {
    private RightOfUseAssignmentRules() {}

    public static RightOfUseAssignmentValidator defaultRightOfUseAssignmentValidator() {
        return new RightOfUseAssignmentValidator(
                new ArrayList<>(List.of(
                        new RightOfUseAssignmentCodePrefixRule("OPS"),
                        new RightOfUseAssignmentSourceLengthRule(255),
                        new RightOfUseAssignmentCodeLengthRule(1000),
                        new RightOfUseAssignmentRequiredSummaryRule("right of use assignment needs this field"),
                        new RightOfUseAssignmentSummaryLengthRule(3600),
                        new RightOfUseAssignmentRequiredSourceRule("right of use assignment needs this field"))));
    }
}
