package com.acme.finance.closeops.journal.schedule;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveJournalAdjustmentRules {
    private AdaptiveJournalAdjustmentRules() {}

    public static AdaptiveJournalAdjustmentValidator defaultAdaptiveJournalAdjustmentValidator() {
        return new AdaptiveJournalAdjustmentValidator(
                new ArrayList<>(List.of(
                        new AdaptiveJournalAdjustmentRequiredTitleRule("adaptive journal adjustment needs an entry"),
                        new AdaptiveJournalAdjustmentThresholdRangeRule(6.1, 3424.3),
                        new AdaptiveJournalAdjustmentAllowedTitleRule(new ArrayList<>(List.of("primary", "global"))),
                        new AdaptiveJournalAdjustmentTagsLimitRule(120, new ArrayList<>(List.of("primary", "strict"))),
                        new AdaptiveJournalAdjustmentStartsAtRangeRule(16, 32))));
    }
}
