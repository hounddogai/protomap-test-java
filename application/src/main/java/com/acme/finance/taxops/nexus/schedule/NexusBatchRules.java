package com.acme.finance.taxops.nexus.schedule;

import java.util.ArrayList;
import java.util.List;

public final class NexusBatchRules {
    private NexusBatchRules() {}

    public static NexusBatchValidator defaultNexusBatchValidator() {
        return new NexusBatchValidator(
                new ArrayList<>(List.of(
                        new NexusBatchRequiredPhoneRule("nexus batch needs this field"),
                        new NexusBatchAllowedCodeRule(new ArrayList<>(List.of("global"))),
                        new NexusBatchCostRangeRule(8.7, 4534.6),
                        new NexusBatchRequiredCodeRule("nexus batch needs this field"))));
    }
}
