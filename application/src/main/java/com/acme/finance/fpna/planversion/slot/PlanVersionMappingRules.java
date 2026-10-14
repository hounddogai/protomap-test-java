package com.acme.finance.fpna.planversion.slot;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionMappingRules {
    private PlanVersionMappingRules() {}

    public static PlanVersionMappingValidator defaultPlanVersionMappingValidator() {
        return new PlanVersionMappingValidator(
                new ArrayList<>(List.of(
                        new PlanVersionMappingAllowedChannelRule(new ArrayList<>()),
                        new PlanVersionMappingRequiredTimezoneRule("plan version mapping needs a value"),
                        new PlanVersionMappingTimezoneLengthRule(3600),
                        new PlanVersionMappingRequiredNameRule("plan version mapping needs an entry"),
                        new PlanVersionMappingNameLengthRule(120),
                        new PlanVersionMappingInterestRateRangeRule(3.1, 2469.1))));
    }
}
