package com.acme.finance.closeops.elimination.draft;

import java.util.ArrayList;
import java.util.List;

public final class CappedEliminationProposalRules {
    private CappedEliminationProposalRules() {}

    public static CappedEliminationProposalValidator defaultCappedEliminationProposalValidator() {
        return new CappedEliminationProposalValidator(
                new ArrayList<>(List.of(
                        new CappedEliminationProposalRetriesRangeRule(16, 32),
                        new CappedEliminationProposalRequiredCodeRule("capped elimination proposal needs a value"),
                        new CappedEliminationProposalCodePrefixRule("X"),
                        new CappedEliminationProposalRequiredNameRule("capped elimination proposal needs a value"))));
    }
}
