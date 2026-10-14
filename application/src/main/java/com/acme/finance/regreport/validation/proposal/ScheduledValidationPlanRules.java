package com.acme.finance.regreport.validation.proposal;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledValidationPlanRules {
    private ScheduledValidationPlanRules() {}

    public static ScheduledValidationPlanValidator defaultScheduledValidationPlanValidator() {
        return new ScheduledValidationPlanValidator(
                new ArrayList<>(List.of(
                        new ScheduledValidationPlanDurationMinutesRangeRule(255, 3600),
                        new ScheduledValidationPlanRequiredCodeRule("scheduled validation plan needs this field"),
                        new ScheduledValidationPlanRequiredCategoryRule("scheduled validation plan needs an entry"))));
    }
}
