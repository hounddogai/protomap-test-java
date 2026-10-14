package com.acme.finance.closeops.journal.journalmapping;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveJournalMappingRules {
    private AdaptiveJournalMappingRules() {}

    public static AdaptiveJournalMappingValidator defaultAdaptiveJournalMappingValidator() {
        return new AdaptiveJournalMappingValidator(
                new ArrayList<>(List.of(
                        new AdaptiveJournalMappingAllowedLabelRule(new ArrayList<>(List.of("primary", "fallback"))),
                        new AdaptiveJournalMappingValueDateRangeRule(120, 3600),
                        new AdaptiveJournalMappingTitleLengthRule(255),
                        new AdaptiveJournalMappingVisibleGuardRule(3600))));
    }
}
