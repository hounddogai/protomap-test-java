package com.acme.finance.taxops.nexus.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class NexusSlotRules {
    private NexusSlotRules() {}

    public static NexusSlotValidator defaultNexusSlotValidator() {
        return new NexusSlotValidator(
                new ArrayList<>(List.of(
                        new NexusSlotUpdatedAtRangeRule(16, 3600),
                        new NexusSlotRateRangeRule(4.6, 2466.5),
                        new NexusSlotCodeLengthRule(86400))));
    }
}
