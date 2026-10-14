package com.acme.finance.fpna.headcountplan.planledger;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanForecastRules {
    private HeadcountPlanForecastRules() {}

    public static HeadcountPlanForecastValidator defaultHeadcountPlanForecastValidator() {
        return new HeadcountPlanForecastValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanForecastRequiredRegionRule("headcount plan forecast needs this field"),
                        new HeadcountPlanForecastCreatedAtRangeRule(80, 3600),
                        new HeadcountPlanForecastRequiredCodeRule("headcount plan forecast needs an entry"))));
    }
}
