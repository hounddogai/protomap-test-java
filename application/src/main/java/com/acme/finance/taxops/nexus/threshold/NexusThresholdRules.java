package com.acme.finance.taxops.nexus.threshold;

import java.util.ArrayList;
import java.util.List;

public final class NexusThresholdRules {
    private NexusThresholdRules() {}

    public static NexusThresholdValidator defaultNexusThresholdValidator() {
        return new NexusThresholdValidator(
                new ArrayList<>(List.of(
                        new NexusThresholdRequiredTimezoneRule("nexus threshold needs this field"),
                        new NexusThresholdScoreRangeRule(4.6, 4882.4),
                        new NexusThresholdRequiredCodeRule("nexus threshold needs this field"))));
    }
}
