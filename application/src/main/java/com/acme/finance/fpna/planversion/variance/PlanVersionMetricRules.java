package com.acme.finance.fpna.planversion.variance;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionMetricRules {
    private PlanVersionMetricRules() {}

    public static PlanVersionMetricValidator defaultPlanVersionMetricValidator() {
        return new PlanVersionMetricValidator(
                new ArrayList<>(List.of(
                        new PlanVersionMetricCodeLengthRule(3600),
                        new PlanVersionMetricRequiredRegionRule("plan version metric needs a value"),
                        new PlanVersionMetricLabelLengthRule(80))));
    }
}
