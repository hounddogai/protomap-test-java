package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class PendingHeadcountPlanOverrideRules {
    private PendingHeadcountPlanOverrideRules() {}

    public static PendingHeadcountPlanOverrideValidator defaultPendingHeadcountPlanOverrideValidator() {
        return new PendingHeadcountPlanOverrideValidator(
                new ArrayList<>(List.of(
                        new PendingHeadcountPlanOverrideRegionLengthRule(3600),
                        new PendingHeadcountPlanOverrideLabelLengthRule(3600),
                        new PendingHeadcountPlanOverrideRequiredRegionRule("pending headcount plan override needs this field"))));
    }
}
