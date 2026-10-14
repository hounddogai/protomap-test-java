package com.acme.finance.taxops.nexus.target;

import java.util.ArrayList;
import java.util.List;

public final class NexusRollupRules {
    private NexusRollupRules() {}

    public static NexusRollupValidator defaultNexusRollupValidator() {
        return new NexusRollupValidator(
                new ArrayList<>(List.of(
                        new NexusRollupDiscountRangeRule(5.5, 707.1),
                        new NexusRollupDescriptionLengthRule(255),
                        new NexusRollupCodeLengthRule(64),
                        new NexusRollupAllowedDescriptionRule(new ArrayList<>(List.of("strict", "manual", "manual"))),
                        new NexusRollupScoreRangeRule(1.1, 3163.9),
                        new NexusRollupRequiredLabelRule("nexus rollup needs this field"))));
    }
}
