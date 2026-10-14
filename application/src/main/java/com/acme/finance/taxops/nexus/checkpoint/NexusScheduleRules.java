package com.acme.finance.taxops.nexus.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class NexusScheduleRules {
    private NexusScheduleRules() {}

    public static NexusScheduleValidator defaultNexusScheduleValidator() {
        return new NexusScheduleValidator(
                new ArrayList<>(List.of(
                        new NexusScheduleTimezoneLengthRule(64),
                        new NexusScheduleCodePrefixRule("OPS"),
                        new NexusScheduleRequiredTimezoneRule("nexus schedule needs this field"),
                        new NexusScheduleAllowedCodeRule(new ArrayList<>(List.of("seasonal", "default"))),
                        new NexusSchedulePhoneLengthRule(64))));
    }
}
