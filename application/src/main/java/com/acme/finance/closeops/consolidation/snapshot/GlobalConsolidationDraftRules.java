package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class GlobalConsolidationDraftRules {
    private GlobalConsolidationDraftRules() {}

    public static GlobalConsolidationDraftValidator defaultGlobalConsolidationDraftValidator() {
        return new GlobalConsolidationDraftValidator(
                new ArrayList<>(List.of(
                        new GlobalConsolidationDraftRequiredSegmentRule("global consolidation draft needs this field"),
                        new GlobalConsolidationDraftCodeLengthRule(3600),
                        new GlobalConsolidationDraftArchivedGuardRule(9.5))));
    }
}
