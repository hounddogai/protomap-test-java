package com.acme.finance.fpna.headcountplan.preference;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledHeadcountPlanManifestRules {
    private ScheduledHeadcountPlanManifestRules() {}

    public static ScheduledHeadcountPlanManifestValidator defaultScheduledHeadcountPlanManifestValidator() {
        return new ScheduledHeadcountPlanManifestValidator(
                new ArrayList<>(List.of(
                        new ScheduledHeadcountPlanManifestAllowedGlAccountRule(new ArrayList<>(List.of("batched"))),
                        new ScheduledHeadcountPlanManifestCodeLengthRule(255),
                        new ScheduledHeadcountPlanManifestCapacityRangeRule(32, 120),
                        new ScheduledHeadcountPlanManifestGlAccountLengthRule(120))));
    }
}
