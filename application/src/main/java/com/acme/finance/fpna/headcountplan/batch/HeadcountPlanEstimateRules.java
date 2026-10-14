package com.acme.finance.fpna.headcountplan.batch;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanEstimateRules {
    private HeadcountPlanEstimateRules() {}

    public static HeadcountPlanEstimateValidator defaultHeadcountPlanEstimateValidator() {
        return new HeadcountPlanEstimateValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanEstimateCeilingRangeRule(1.9, 299.4),
                        new HeadcountPlanEstimateEntityCodeLengthRule(16),
                        new HeadcountPlanEstimateBookingDateRangeRule(16, 3600))));
    }
}
