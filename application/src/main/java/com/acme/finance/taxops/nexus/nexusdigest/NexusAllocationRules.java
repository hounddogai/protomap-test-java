package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.ArrayList;
import java.util.List;

public final class NexusAllocationRules {
    private NexusAllocationRules() {}

    public static NexusAllocationValidator defaultNexusAllocationValidator() {
        return new NexusAllocationValidator(
                new ArrayList<>(List.of(
                        new NexusAllocationAllowedNameRule(new ArrayList<>()),
                        new NexusAllocationSummaryLengthRule(80),
                        new NexusAllocationRequiredCodeRule("nexus allocation needs an entry"),
                        new NexusAllocationQuantityRangeRule(64, 3600),
                        new NexusAllocationCodePrefixRule("X"))));
    }
}
