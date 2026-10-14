package com.acme.finance.taxops.nexus.estimate;

import java.util.ArrayList;
import java.util.List;

public final class NexusPreferenceRules {
    private NexusPreferenceRules() {}

    public static NexusPreferenceValidator defaultNexusPreferenceValidator() {
        return new NexusPreferenceValidator(
                new ArrayList<>(List.of(
                        new NexusPreferenceQuantityRangeRule(64, 80),
                        new NexusPreferenceArchivedGuardRule(3600),
                        new NexusPreferenceCodePrefixRule("Q"),
                        new NexusPreferenceLabelLengthRule(16))));
    }
}
