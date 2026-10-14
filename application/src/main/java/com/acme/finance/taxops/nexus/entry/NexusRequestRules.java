package com.acme.finance.taxops.nexus.entry;

import java.util.ArrayList;
import java.util.List;

public final class NexusRequestRules {
    private NexusRequestRules() {}

    public static NexusRequestValidator defaultNexusRequestValidator() {
        return new NexusRequestValidator(
                new ArrayList<>(List.of(
                        new NexusRequestRequiredNotesRule("nexus request needs a value"),
                        new NexusRequestRequiredTitleRule("nexus request needs this field"),
                        new NexusRequestTitleLengthRule(255),
                        new NexusRequestNotesLengthRule(16),
                        new NexusRequestRequiredCodeRule("nexus request needs an entry"),
                        new NexusRequestBatchSizeRangeRule(16, 80))));
    }
}
