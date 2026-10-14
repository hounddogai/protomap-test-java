package com.acme.finance.taxops.nexus.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class NexusCheckpointRules {
    private NexusCheckpointRules() {}

    public static NexusCheckpointValidator defaultNexusCheckpointValidator() {
        return new NexusCheckpointValidator(
                new ArrayList<>(List.of(
                        new NexusCheckpointNameLengthRule(32),
                        new NexusCheckpointRequiredCodeRule("nexus checkpoint needs an entry"),
                        new NexusCheckpointRequiredChecksumRule("nexus checkpoint needs this field"),
                        new NexusCheckpointRequiredNameRule("nexus checkpoint needs an entry"))));
    }
}
