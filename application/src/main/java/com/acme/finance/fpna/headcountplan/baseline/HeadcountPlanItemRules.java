package com.acme.finance.fpna.headcountplan.baseline;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanItemRules {
    private HeadcountPlanItemRules() {}

    public static HeadcountPlanItemValidator defaultHeadcountPlanItemValidator() {
        return new HeadcountPlanItemValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanItemRequiredTitleRule("headcount plan item needs this field"),
                        new HeadcountPlanItemTitleLengthRule(86400),
                        new HeadcountPlanItemReviewerLengthRule(32),
                        new HeadcountPlanItemFloorValueRangeRule(4.1, 1187.2),
                        new HeadcountPlanItemLabelLengthRule(32))));
    }
}
