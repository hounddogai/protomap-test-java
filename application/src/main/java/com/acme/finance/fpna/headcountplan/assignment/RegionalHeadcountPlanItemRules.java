package com.acme.finance.fpna.headcountplan.assignment;

import java.util.ArrayList;
import java.util.List;

public final class RegionalHeadcountPlanItemRules {
    private RegionalHeadcountPlanItemRules() {}

    public static RegionalHeadcountPlanItemValidator defaultRegionalHeadcountPlanItemValidator() {
        return new RegionalHeadcountPlanItemValidator(
                new ArrayList<>(List.of(
                        new RegionalHeadcountPlanItemLabelLengthRule(16),
                        new RegionalHeadcountPlanItemWeightRangeRule(7.8, 1880.0),
                        new RegionalHeadcountPlanItemAllowedPhoneRule(new ArrayList<>()))));
    }
}
