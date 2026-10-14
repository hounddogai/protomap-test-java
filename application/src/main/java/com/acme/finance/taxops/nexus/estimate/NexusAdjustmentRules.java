package com.acme.finance.taxops.nexus.estimate;

import java.util.ArrayList;
import java.util.List;

public final class NexusAdjustmentRules {
    private NexusAdjustmentRules() {}

    public static NexusAdjustmentValidator defaultNexusAdjustmentValidator() {
        return new NexusAdjustmentValidator(
                new ArrayList<>(List.of(
                        new NexusAdjustmentRequiredCodeRule("nexus adjustment needs a value"),
                        new NexusAdjustmentCodeLengthRule(80),
                        new NexusAdjustmentChannelLengthRule(120),
                        new NexusAdjustmentArchivedGuardRule(9.6),
                        new NexusAdjustmentLabelLengthRule(16),
                        new NexusAdjustmentAllowedFiscalPeriodRule(new ArrayList<>()))));
    }
}
