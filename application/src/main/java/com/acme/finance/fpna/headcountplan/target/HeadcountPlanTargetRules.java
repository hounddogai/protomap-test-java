package com.acme.finance.fpna.headcountplan.target;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanTargetRules {
    private HeadcountPlanTargetRules() {}

    public static HeadcountPlanTargetValidator defaultHeadcountPlanTargetValidator() {
        return new HeadcountPlanTargetValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanTargetRequiredCodeRule("headcount plan target needs an entry"),
                        new HeadcountPlanTargetCodeLengthRule(64),
                        new HeadcountPlanTargetApprovedGuardRule(1.2),
                        new HeadcountPlanTargetPriorityRangeRule(255, 3600),
                        new HeadcountPlanTargetValueDateRangeRule(80, 3600))));
    }
}
