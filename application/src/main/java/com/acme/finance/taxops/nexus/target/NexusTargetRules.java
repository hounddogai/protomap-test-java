package com.acme.finance.taxops.nexus.target;

import java.util.ArrayList;
import java.util.List;

public final class NexusTargetRules {
    private NexusTargetRules() {}

    public static NexusTargetValidator defaultNexusTargetValidator() {
        return new NexusTargetValidator(
                new ArrayList<>(List.of(
                        new NexusTargetCodeLengthRule(255),
                        new NexusTargetRequiredCodeRule("nexus target needs this field"),
                        new NexusTargetCodePrefixRule("ACM"),
                        new NexusTargetRetriesRangeRule(16, 1000),
                        new NexusTargetRequiredChannelRule("nexus target needs this field"),
                        new NexusTargetRequiredTitleRule("nexus target needs a value"))));
    }
}
