package com.acme.finance.fpna.headcountplan.tier;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanTierRules {
    private HeadcountPlanTierRules() {}

    public static HeadcountPlanTierValidator defaultHeadcountPlanTierValidator() {
        return new HeadcountPlanTierValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanTierCodePrefixRule("Q"),
                        new HeadcountPlanTierAllowedNameRule(new ArrayList<>(List.of("lenient", "weighted"))),
                        new HeadcountPlanTierNameLengthRule(86400),
                        new HeadcountPlanTierRequiredCodeRule("headcount plan tier needs an entry"),
                        new HeadcountPlanTierWindowDaysRangeRule(80, 3600),
                        new HeadcountPlanTierRequiredNameRule("headcount plan tier needs an entry"))));
    }
}
