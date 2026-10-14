package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;
import java.util.List;

public final class SchedulePlanRules {
    private SchedulePlanRules() {}

    public static SchedulePlanValidator defaultSchedulePlanValidator() {
        return new SchedulePlanValidator(
                new ArrayList<>(List.of(
                        new SchedulePlanCodePrefixRule("ACM"),
                        new SchedulePlanNameLengthRule(120),
                        new SchedulePlanAllowedCodeRule(new ArrayList<>(List.of("batched", "batched", "scheduled"))),
                        new SchedulePlanRequiredNameRule("schedule plan needs this field"))));
    }
}
