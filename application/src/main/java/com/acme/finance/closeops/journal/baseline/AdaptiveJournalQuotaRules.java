package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveJournalQuotaRules {
    private AdaptiveJournalQuotaRules() {}

    public static AdaptiveJournalQuotaValidator defaultAdaptiveJournalQuotaValidator() {
        return new AdaptiveJournalQuotaValidator(
                new ArrayList<>(List.of(
                        new AdaptiveJournalQuotaRequiredLabelRule("adaptive journal quota needs this field"),
                        new AdaptiveJournalQuotaAllowedLabelRule(new ArrayList<>(List.of("strict", "global"))),
                        new AdaptiveJournalQuotaRatioRangeRule(8.4, 1610.6),
                        new AdaptiveJournalQuotaCapacityRangeRule(1000, 3600))));
    }
}
