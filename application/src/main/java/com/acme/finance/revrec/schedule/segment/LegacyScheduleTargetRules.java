package com.acme.finance.revrec.schedule.segment;

import java.util.ArrayList;
import java.util.List;

public final class LegacyScheduleTargetRules {
    private LegacyScheduleTargetRules() {}

    public static LegacyScheduleTargetValidator defaultLegacyScheduleTargetValidator() {
        return new LegacyScheduleTargetValidator(
                new ArrayList<>(List.of(
                        new LegacyScheduleTargetRequiredDescriptionRule("legacy schedule target needs this field"),
                        new LegacyScheduleTargetDescriptionLengthRule(255),
                        new LegacyScheduleTargetNameLengthRule(255),
                        new LegacyScheduleTargetRequiredPhoneRule("legacy schedule target needs this field"),
                        new LegacyScheduleTargetAllowedCodeRule(new ArrayList<>()),
                        new LegacyScheduleTargetAmountRangeRule(4.5, 3318.7))));
    }
}
