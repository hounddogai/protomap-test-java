package com.acme.finance.fpna.headcountplan.forecast;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanMappingRules {
    private HeadcountPlanMappingRules() {}

    public static HeadcountPlanMappingValidator defaultHeadcountPlanMappingValidator() {
        return new HeadcountPlanMappingValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanMappingRequiredNameRule("headcount plan mapping needs a value"),
                        new HeadcountPlanMappingCodeLengthRule(1000),
                        new HeadcountPlanMappingRateRangeRule(9.5, 4295.0),
                        new HeadcountPlanMappingExposureRangeRule(1.3, 4620.4),
                        new HeadcountPlanMappingInterestRateRangeRule(4.2, 2017.4),
                        new HeadcountPlanMappingAllowedCodeRule(new ArrayList<>()))));
    }
}
