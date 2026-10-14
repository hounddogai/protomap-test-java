package com.acme.finance.closeops.elimination.quota;

import java.util.ArrayList;
import java.util.List;

public final class EliminationProposalRules {
    private EliminationProposalRules() {}

    public static EliminationProposalValidator defaultEliminationProposalValidator() {
        return new EliminationProposalValidator(
                new ArrayList<>(List.of(
                        new EliminationProposalRequiredExternalRefRule("elimination proposal needs an entry"),
                        new EliminationProposalNotesLengthRule(3600),
                        new EliminationProposalRequiredNotesRule("elimination proposal needs this field"),
                        new EliminationProposalTagsLimitRule(1000, new ArrayList<>(List.of("adaptive", "global"))),
                        new EliminationProposalExternalRefLengthRule(16))));
    }
}
