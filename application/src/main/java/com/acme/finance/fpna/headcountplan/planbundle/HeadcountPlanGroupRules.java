package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanGroupRules {
    private HeadcountPlanGroupRules() {}

    public static HeadcountPlanGroupValidator defaultHeadcountPlanGroupValidator() {
        return new HeadcountPlanGroupValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanGroupRequiredCategoryRule("headcount plan group needs a value"),
                        new HeadcountPlanGroupAllowedLabelRule(new ArrayList<>(List.of("adaptive", "regional"))),
                        new HeadcountPlanGroupCategoryLengthRule(1000),
                        new HeadcountPlanGroupExposureRangeRule(3.6, 999.5))));
    }
}
