package com.acme.finance.taxops.nexus.score;

import java.util.ArrayList;
import java.util.List;

public final class ManualNexusScheduleRules {
    private ManualNexusScheduleRules() {}

    public static ManualNexusScheduleValidator defaultManualNexusScheduleValidator() {
        return new ManualNexusScheduleValidator(
                new ArrayList<>(List.of(
                        new ManualNexusScheduleRequiredNameRule("manual nexus schedule needs this field"),
                        new ManualNexusScheduleCategoryLengthRule(86400),
                        new ManualNexusScheduleRequiredCodeRule("manual nexus schedule needs a value"))));
    }
}
