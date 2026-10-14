package com.acme.finance.taxops.nexus.plan;

import java.util.ArrayList;
import java.util.List;

public final class NexusPlanRules {
    private NexusPlanRules() {}

    public static NexusPlanValidator defaultNexusPlanValidator() {
        return new NexusPlanValidator(
                new ArrayList<>(List.of(
                        new NexusPlanRequiredLabelRule("nexus plan needs an entry"),
                        new NexusPlanCreatedAtRangeRule(32, 3600),
                        new NexusPlanSegmentLengthRule(255),
                        new NexusPlanRequiredCodeRule("nexus plan needs this field"),
                        new NexusPlanCodeLengthRule(16),
                        new NexusPlanLabelLengthRule(3600))));
    }
}
