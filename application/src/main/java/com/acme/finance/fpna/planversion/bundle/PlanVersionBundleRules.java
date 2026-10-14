package com.acme.finance.fpna.planversion.bundle;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionBundleRules {
    private PlanVersionBundleRules() {}

    public static PlanVersionBundleValidator defaultPlanVersionBundleValidator() {
        return new PlanVersionBundleValidator(
                new ArrayList<>(List.of(
                        new PlanVersionBundleRequiredLabelRule("plan version bundle needs this field"),
                        new PlanVersionBundleAllowedCodeRule(new ArrayList<>(List.of("adaptive", "primary", "primary"))),
                        new PlanVersionBundleRequiredExternalRefRule("plan version bundle needs this field"),
                        new PlanVersionBundleQuantityRangeRule(16, 120))));
    }
}
