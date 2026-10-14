package com.acme.finance.taxops.nexus.template;

import java.util.ArrayList;
import java.util.List;

public final class NexusRecordRules {
    private NexusRecordRules() {}

    public static NexusRecordValidator defaultNexusRecordValidator() {
        return new NexusRecordValidator(
                new ArrayList<>(List.of(
                        new NexusRecordRequiredCodeRule("nexus record needs this field"),
                        new NexusRecordBatchSizeRangeRule(1000, 3600),
                        new NexusRecordActiveGuardRule(32))));
    }
}
