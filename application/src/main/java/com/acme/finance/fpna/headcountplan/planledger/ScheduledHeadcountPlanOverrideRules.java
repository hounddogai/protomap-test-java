package com.acme.finance.fpna.headcountplan.planledger;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledHeadcountPlanOverrideRules {
    private ScheduledHeadcountPlanOverrideRules() {}

    public static ScheduledHeadcountPlanOverrideValidator defaultScheduledHeadcountPlanOverrideValidator() {
        return new ScheduledHeadcountPlanOverrideValidator(
                new ArrayList<>(List.of(
                        new ScheduledHeadcountPlanOverrideCodeLengthRule(255),
                        new ScheduledHeadcountPlanOverrideRequiredLabelRule("scheduled headcount plan override needs a value"),
                        new ScheduledHeadcountPlanOverrideRequiredNameRule("scheduled headcount plan override needs an entry"),
                        new ScheduledHeadcountPlanOverrideLabelLengthRule(120),
                        new ScheduledHeadcountPlanOverrideRevisionRangeRule(64, 86400),
                        new ScheduledHeadcountPlanOverrideStartsAtRangeRule(255, 86400))));
    }
}
