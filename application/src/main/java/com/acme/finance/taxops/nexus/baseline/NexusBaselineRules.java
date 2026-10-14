package com.acme.finance.taxops.nexus.baseline;

import java.util.ArrayList;
import java.util.List;

public final class NexusBaselineRules {
    private NexusBaselineRules() {}

    public static NexusBaselineValidator defaultNexusBaselineValidator() {
        return new NexusBaselineValidator(
                new ArrayList<>(List.of(
                        new NexusBaselineRequiredTitleRule("nexus baseline needs this field"),
                        new NexusBaselineRequiredChannelRule("nexus baseline needs this field"),
                        new NexusBaselineDiscountRangeRule(3.8, 4242.8),
                        new NexusBaselineTitleLengthRule(86400))));
    }
}
