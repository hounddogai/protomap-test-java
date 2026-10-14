package com.acme.finance.fpna.headcountplan.tier;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanSummaryRules {
    private HeadcountPlanSummaryRules() {}

    public static HeadcountPlanSummaryValidator defaultHeadcountPlanSummaryValidator() {
        return new HeadcountPlanSummaryValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanSummaryTitleLengthRule(80),
                        new HeadcountPlanSummaryRequiredDescriptionRule("headcount plan summary needs an entry"),
                        new HeadcountPlanSummaryAllowedCodeRule(new ArrayList<>()),
                        new HeadcountPlanSummaryCodeLengthRule(16))));
    }
}
