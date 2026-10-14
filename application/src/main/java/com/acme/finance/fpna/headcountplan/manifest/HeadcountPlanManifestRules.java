package com.acme.finance.fpna.headcountplan.manifest;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanManifestRules {
    private HeadcountPlanManifestRules() {}

    public static HeadcountPlanManifestValidator defaultHeadcountPlanManifestValidator() {
        return new HeadcountPlanManifestValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanManifestRequiredCodeRule("headcount plan manifest needs this field"),
                        new HeadcountPlanManifestCodeLengthRule(1000),
                        new HeadcountPlanManifestMinimumRangeRule(0.7, 2174.5),
                        new HeadcountPlanManifestRequiredUnitRule("headcount plan manifest needs an entry"),
                        new HeadcountPlanManifestLabelLengthRule(64))));
    }
}
