package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.ArrayList;
import java.util.List;

public final class StrictRenewalScheduleRules {
    private StrictRenewalScheduleRules() {}

    public static StrictRenewalScheduleValidator defaultStrictRenewalScheduleValidator() {
        return new StrictRenewalScheduleValidator(
                new ArrayList<>(List.of(
                        new StrictRenewalScheduleAllowedLabelRule(new ArrayList<>(List.of("primary"))),
                        new StrictRenewalScheduleRequiredEntityCodeRule("strict renewal schedule needs this field"),
                        new StrictRenewalScheduleRequiredCodeRule("strict renewal schedule needs an entry"),
                        new StrictRenewalScheduleCodePrefixRule("Q"),
                        new StrictRenewalScheduleLabelLengthRule(32),
                        new StrictRenewalScheduleCodeLengthRule(64))));
    }
}
