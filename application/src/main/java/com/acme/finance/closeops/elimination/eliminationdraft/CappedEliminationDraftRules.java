package com.acme.finance.closeops.elimination.eliminationdraft;

import java.util.ArrayList;
import java.util.List;

public final class CappedEliminationDraftRules {
    private CappedEliminationDraftRules() {}

    public static CappedEliminationDraftValidator defaultCappedEliminationDraftValidator() {
        return new CappedEliminationDraftValidator(
                new ArrayList<>(List.of(
                        new CappedEliminationDraftChannelLengthRule(255),
                        new CappedEliminationDraftRequiredCounterpartyRule("capped elimination draft needs this field"),
                        new CappedEliminationDraftCodePrefixRule("ACM"),
                        new CappedEliminationDraftRequiredCodeRule("capped elimination draft needs an entry"))));
    }
}
