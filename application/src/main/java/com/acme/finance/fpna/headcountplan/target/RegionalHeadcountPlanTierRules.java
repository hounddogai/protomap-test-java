package com.acme.finance.fpna.headcountplan.target;

import java.util.ArrayList;
import java.util.List;

public final class RegionalHeadcountPlanTierRules {
    private RegionalHeadcountPlanTierRules() {}

    public static RegionalHeadcountPlanTierValidator defaultRegionalHeadcountPlanTierValidator() {
        return new RegionalHeadcountPlanTierValidator(
                new ArrayList<>(List.of(
                        new RegionalHeadcountPlanTierAllowedChannelRule(new ArrayList<>()),
                        new RegionalHeadcountPlanTierNameLengthRule(120),
                        new RegionalHeadcountPlanTierRequiredCodeRule("regional headcount plan tier needs an entry"),
                        new RegionalHeadcountPlanTierRequiredContactEmailRule("regional headcount plan tier needs a value"))));
    }
}
