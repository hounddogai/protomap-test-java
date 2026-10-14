package com.acme.finance.taxops.nexus.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class NexusOverrideRules {
    private NexusOverrideRules() {}

    public static NexusOverrideValidator defaultNexusOverrideValidator() {
        return new NexusOverrideValidator(
                new ArrayList<>(List.of(
                        new NexusOverrideCodePrefixRule("Q"),
                        new NexusOverrideSequenceRangeRule(255, 86400),
                        new NexusOverrideRequiredCodeRule("nexus override needs a value"),
                        new NexusOverridePhoneLengthRule(86400),
                        new NexusOverrideRequiredPhoneRule("nexus override needs this field"),
                        new NexusOverrideAllowedPhoneRule(new ArrayList<>(List.of("legacy", "pending"))))));
    }
}
