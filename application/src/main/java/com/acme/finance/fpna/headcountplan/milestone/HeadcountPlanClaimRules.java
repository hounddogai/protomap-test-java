package com.acme.finance.fpna.headcountplan.milestone;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanClaimRules {
    private HeadcountPlanClaimRules() {}

    public static HeadcountPlanClaimValidator defaultHeadcountPlanClaimValidator() {
        return new HeadcountPlanClaimValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanClaimChannelLengthRule(32),
                        new HeadcountPlanClaimRequiredCounterpartyRule("headcount plan claim needs an entry"),
                        new HeadcountPlanClaimAllowedSummaryRule(new ArrayList<>(List.of("rolling", "fallback", "rolling"))),
                        new HeadcountPlanClaimRequiredLabelRule("headcount plan claim needs a value"),
                        new HeadcountPlanClaimRequiredChannelRule("headcount plan claim needs a value"),
                        new HeadcountPlanClaimLabelLengthRule(1000))));
    }
}
