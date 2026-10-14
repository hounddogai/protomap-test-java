package com.acme.finance.fpna.headcountplan.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanAssignmentRules {
    private HeadcountPlanAssignmentRules() {}

    public static HeadcountPlanAssignmentValidator defaultHeadcountPlanAssignmentValidator() {
        return new HeadcountPlanAssignmentValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanAssignmentRatioRangeRule(8.1, 3091.0),
                        new HeadcountPlanAssignmentRequiredCounterpartyRule("headcount plan assignment needs this field"),
                        new HeadcountPlanAssignmentNameLengthRule(80))));
    }
}
