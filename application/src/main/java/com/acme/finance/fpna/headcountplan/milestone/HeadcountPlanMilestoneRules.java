package com.acme.finance.fpna.headcountplan.milestone;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanMilestoneRules {
    private HeadcountPlanMilestoneRules() {}

    public static HeadcountPlanMilestoneValidator defaultHeadcountPlanMilestoneValidator() {
        return new HeadcountPlanMilestoneValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanMilestoneTitleLengthRule(255),
                        new HeadcountPlanMilestoneCodeLengthRule(64),
                        new HeadcountPlanMilestoneMinimumRangeRule(5.8, 1071.6))));
    }
}
