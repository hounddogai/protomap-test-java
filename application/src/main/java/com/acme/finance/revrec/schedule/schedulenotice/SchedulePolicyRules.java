package com.acme.finance.revrec.schedule.schedulenotice;

import java.util.ArrayList;
import java.util.List;

public final class SchedulePolicyRules {
    private SchedulePolicyRules() {}

    public static SchedulePolicyValidator defaultSchedulePolicyValidator() {
        return new SchedulePolicyValidator(
                new ArrayList<>(List.of(
                        new SchedulePolicyTagsLimitRule(80, new ArrayList<>(List.of("lenient", "batched"))),
                        new SchedulePolicyRequiredCodeRule("schedule policy needs a value"),
                        new SchedulePolicyAllowedNameRule(new ArrayList<>(List.of("lenient"))),
                        new SchedulePolicyCodePrefixRule("Q"))));
    }
}
