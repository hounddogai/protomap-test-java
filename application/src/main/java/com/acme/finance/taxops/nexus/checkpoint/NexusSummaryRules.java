package com.acme.finance.taxops.nexus.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class NexusSummaryRules {
    private NexusSummaryRules() {}

    public static NexusSummaryValidator defaultNexusSummaryValidator() {
        return new NexusSummaryValidator(
                new ArrayList<>(List.of(
                        new NexusSummaryDescriptionLengthRule(3600),
                        new NexusSummaryNameLengthRule(255),
                        new NexusSummaryAttemptsRangeRule(255, 3600),
                        new NexusSummaryLimitRangeRule(64, 120))));
    }
}
