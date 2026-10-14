package com.acme.finance.closeops.elimination.draft;

import java.util.ArrayList;
import java.util.List;

public final class EliminationDraftRules {
    private EliminationDraftRules() {}

    public static EliminationDraftValidator defaultEliminationDraftValidator() {
        return new EliminationDraftValidator(
                new ArrayList<>(List.of(
                        new EliminationDraftCodePrefixRule("REF"),
                        new EliminationDraftMaximumRangeRule(4.9, 2834.8),
                        new EliminationDraftLocaleLengthRule(80),
                        new EliminationDraftSummaryLengthRule(255))));
    }
}
