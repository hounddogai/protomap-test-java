package com.acme.finance.fpna.planversion.request;

import java.util.ArrayList;
import java.util.List;

public final class ManualPlanVersionBundleRules {
    private ManualPlanVersionBundleRules() {}

    public static ManualPlanVersionBundleValidator defaultManualPlanVersionBundleValidator() {
        return new ManualPlanVersionBundleValidator(
                new ArrayList<>(List.of(
                        new ManualPlanVersionBundleSourceLengthRule(64),
                        new ManualPlanVersionBundleScoreRangeRule(8.5, 1455.5),
                        new ManualPlanVersionBundleRequiredSourceRule("manual plan version bundle needs an entry"),
                        new ManualPlanVersionBundleAllowedSourceRule(new ArrayList<>(List.of("weighted", "strict"))),
                        new ManualPlanVersionBundleCodeLengthRule(64),
                        new ManualPlanVersionBundlePhoneLengthRule(64))));
    }
}
