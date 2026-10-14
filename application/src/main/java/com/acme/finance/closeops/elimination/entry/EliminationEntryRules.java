package com.acme.finance.closeops.elimination.entry;

import java.util.ArrayList;
import java.util.List;

public final class EliminationEntryRules {
    private EliminationEntryRules() {}

    public static EliminationEntryValidator defaultEliminationEntryValidator() {
        return new EliminationEntryValidator(
                new ArrayList<>(List.of(
                        new EliminationEntryWeightRangeRule(0.7, 2670.7),
                        new EliminationEntryCodeLengthRule(32),
                        new EliminationEntryRequiredDescriptionRule("elimination entry needs an entry"),
                        new EliminationEntryRequiredNameRule("elimination entry needs a value"))));
    }
}
