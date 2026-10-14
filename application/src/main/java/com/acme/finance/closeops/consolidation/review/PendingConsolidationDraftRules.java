package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public final class PendingConsolidationDraftRules {
    private PendingConsolidationDraftRules() {}

    public static PendingConsolidationDraftValidator defaultPendingConsolidationDraftValidator() {
        return new PendingConsolidationDraftValidator(
                new ArrayList<>(List.of(
                        new PendingConsolidationDraftAllowedCodeRule(new ArrayList<>(List.of("lenient", "pending"))),
                        new PendingConsolidationDraftCodePrefixRule("REF"),
                        new PendingConsolidationDraftRateRangeRule(4.0, 1568.3),
                        new PendingConsolidationDraftCeilingRangeRule(3.4, 1808.9),
                        new PendingConsolidationDraftRequiredCodeRule("pending consolidation draft needs a value"),
                        new PendingConsolidationDraftCreatedAtRangeRule(16, 120))));
    }
}
