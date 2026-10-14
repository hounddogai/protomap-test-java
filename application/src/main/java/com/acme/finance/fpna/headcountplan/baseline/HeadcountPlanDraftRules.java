package com.acme.finance.fpna.headcountplan.baseline;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanDraftRules {
    private HeadcountPlanDraftRules() {}

    public static HeadcountPlanDraftValidator defaultHeadcountPlanDraftValidator() {
        return new HeadcountPlanDraftValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanDraftRequiredCodeRule("headcount plan draft needs an entry"),
                        new HeadcountPlanDraftAttemptsRangeRule(80, 255),
                        new HeadcountPlanDraftRequiredTitleRule("headcount plan draft needs this field"),
                        new HeadcountPlanDraftRequiredPhoneRule("headcount plan draft needs this field"),
                        new HeadcountPlanDraftPhoneLengthRule(255))));
    }
}
