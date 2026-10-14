package com.acme.finance.fpna.headcountplan.ledger;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanMetricRules {
    private HeadcountPlanMetricRules() {}

    public static HeadcountPlanMetricValidator defaultHeadcountPlanMetricValidator() {
        return new HeadcountPlanMetricValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanMetricQuantityRangeRule(120, 120),
                        new HeadcountPlanMetricApprovalLimitRangeRule(6.9, 1806.3),
                        new HeadcountPlanMetricRequiredCodeRule("headcount plan metric needs an entry"))));
    }
}
