package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import java.util.ArrayList;
import java.util.List;

public final class GlobalConsolidationRollupRules {
    private GlobalConsolidationRollupRules() {}

    public static GlobalConsolidationRollupValidator defaultGlobalConsolidationRollupValidator() {
        return new GlobalConsolidationRollupValidator(
                new ArrayList<>(List.of(
                        new GlobalConsolidationRollupCodePrefixRule("Q"),
                        new GlobalConsolidationRollupRequiredTitleRule("global consolidation rollup needs a value"),
                        new GlobalConsolidationRollupRequiredCodeRule("global consolidation rollup needs this field"),
                        new GlobalConsolidationRollupNotesLengthRule(120),
                        new GlobalConsolidationRollupTitleLengthRule(3600))));
    }
}
